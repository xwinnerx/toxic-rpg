import java.io.*;
import java.nio.file.*;
import java.util.*;

/**
 * RcDump — unpack .rc script containers and disassemble .s compiled scripts
 * of "Heroes Of Warcraft DOTA" (J2ME). Formats reverse-engineered from
 * an.java (rc), m.java (s), i.java (VM).
 *
 * Usage: java RcDump.java <jarDir> <outDir>
 */
public class RcDump {
    static Map<Integer, String> hashNames = new HashMap<>(); // uppercase-hash -> real name
    static Set<String> candidates = new TreeSet<>();

    public static void main(String[] args) throws Exception {
        Path jar = Paths.get(args[0]);
        Path out = Paths.get(args[1]);
        Files.createDirectories(out);

        // seed candidates from decompiled code references
        String[] seeds = {
            "/gamess/begin.s", "/gamess/mainmenu.s", "/gamess/sms.s", "/gamess/start.s",
            "/npc/backTown.s", "/npc/npc_spot.s", "/npc/npc_pill.s", "/npc/npc_jineng.s",
            "/npc/npc_finish.s", "/npc/npc_mpover.s", "/npc/chenghao.s"
        };
        candidates.addAll(Arrays.asList(seeds));

        // seed from map dirs: /map/<dir>/<base>.s etc.
        Path mapDir = jar.resolve("map");
        if (Files.isDirectory(mapDir)) {
            for (Path p : Files.newDirectoryStream(mapDir)) {
                if (Files.isDirectory(p)) {
                    String d = p.getFileName().toString();
                    candidates.add("/map/" + d + ".s");
                    String base = d.contains("-") ? d.substring(d.indexOf('-') + 1) : d;
                    candidates.add("/map/" + base + ".s");
                    // event scripts from .eve
                    for (Path f : Files.newDirectoryStream(p)) {
                        String fn = f.getFileName().toString();
                        if (fn.endsWith(".eve")) {
                            try { for (String ev : readEveScripts(f)) candidates.add("/map/" + d + ev); } catch (Exception e) {}
                        }
                    }
                }
            }
        }

        // generated candidates: transition scripts "<baseFrom>-<baseTo>.s" in every map dir
        List<String> dirs = new ArrayList<>(), bases = new ArrayList<>();
        if (Files.isDirectory(mapDir)) {
            for (Path p : Files.newDirectoryStream(mapDir)) {
                if (Files.isDirectory(p)) {
                    String d = p.getFileName().toString();
                    dirs.add(d);
                    bases.add(d.contains("-") ? d.substring(d.indexOf('-') + 1) : d);
                }
            }
        }
        String[] words = {"back", "stop", "door", "key", "tip", "help", "letter", "take", "stone",
            "volume", "prevent", "prevent1", "prevent2", "search", "message", "stage", "beach",
            "mountain", "end", "teach", "teach1", "teach2", "teach3", "teach4", "teach5", "teach6",
            "teach7", "teach8", "setcamera", "threaten", "guanggao", "baitan1", "baitan2", "wc1", "wc2",
            "rylk", "rylkback", "ten", "ten1", "ten2", "ten3", "ten4", "ten5", "stop1", "stop2",
            "stop11", "stop22", "stop33", "boss", "xboss", "fb", "init", "open", "close"};
        for (int di = 0; di < dirs.size(); di++) {
            String d = dirs.get(di);
            for (String b2 : bases) candidates.add("/map/" + d + "/" + bases.get(di) + "-" + b2 + ".s");
            for (String w : words) candidates.add("/map/" + d + "/" + w + ".s");
            for (String dd : dirs) candidates.add("/map/" + d + "/" + dd + ".s");
            candidates.add("/map/" + d + "/fb-" + bases.get(di) + ".s");
        }

        String[] rcs = {"gamess.rc", "map.rc", "npc.rc", "ss.rc"};
        List<Object[]> allPacks = new ArrayList<>(); // name, entries
        for (String rc : rcs) {
            Path f = jar.resolve(rc);
            if (!Files.exists(f)) continue;
            List<int[]> entries = new ArrayList<>(); // hash, off, len, extra
            byte[] data = parseRc(Files.readAllBytes(f), entries);
            allPacks.add(new Object[]{rc, entries, data});
        }

        // iterate: parse entries, collect imports & string constants ending in .s, resolve names
        for (int pass = 0; pass < 6; pass++) {
            for (String c : candidates) {
                hashNames.put(c.toUpperCase().hashCode(), c);
            }
            boolean grew = false;
            for (Object[] pk : allPacks) {
                List<int[]> entries = (List<int[]>) pk[1];
                byte[] data = (byte[]) pk[2];
                for (int[] e : entries) {
                    try {
                        SFile sf = parseS(Arrays.copyOfRange(data, e[1], e[1] + e[2]));
                        for (String imp : sf.imports) {
                            if (candidates.add("/" + imp + ".s")) grew = true;
                        }
                        for (String sc : sf.strings) {
                            if (sc.endsWith(".s") && sc.startsWith("/")) {
                                if (candidates.add(sc)) grew = true;
                            }
                        }
                    } catch (Exception ex) { /* not a valid s? */ }
                }
            }
            if (!grew) break;
        }

        PrintWriter idx = new PrintWriter(out.resolve("INDEX.txt").toFile(), "UTF-8");
        for (Object[] pk : allPacks) {
            String rc = (String) pk[0];
            List<int[]> entries = (List<int[]>) pk[1];
            byte[] data = (byte[]) pk[2];
            idx.println("=== " + rc + " : " + entries.size() + " entries ===");
            Path sub = out.resolve(rc.replace(".rc", ""));
            Files.createDirectories(sub);
            // sort by offset for stable listing
            entries.sort(Comparator.comparingInt(a -> a[1]));
            for (int[] e : entries) {
                String name = hashNames.get(e[0]);
                String label = name != null ? name : String.format("UNKNOWN_%08x", e[0]);
                idx.printf("hash=%08x off=%-8d len=%-6d extra=%-6d name=%s%n", e[0], e[1], e[2], e[3], label);
                String fn = label.replace("/", "_").replaceAll("^_", "");
                try {
                    SFile sf = parseS(Arrays.copyOfRange(data, e[1], e[1] + e[2]));
                    try (PrintWriter pw = new PrintWriter(sub.resolve(fn + ".txt").toFile(), "UTF-8")) {
                        dump(sf, label, pw);
                    }
                } catch (Exception ex) {
                    idx.println("   PARSE ERROR: " + ex);
                }
            }
        }
        idx.close();
        System.out.println("candidates=" + candidates.size() + " resolved. Done.");
    }

    // ---- .eve reading (aa.java): magic BEVE, u8 ver, u16LE count, {u16LE id, u16LE x, u16LE y, str} ; str = u8 len + len*u16LE
    static List<String> readEveScripts(Path f) throws IOException {
        List<String> res = new ArrayList<>();
        byte[] b = Files.readAllBytes(f);
        DataInputStream in = new DataInputStream(new ByteArrayInputStream(b));
        int magic = in.readInt();
        if (magic != 0x42455645) return res;
        in.readUnsignedByte();
        int n = readU16LE(in);
        for (int i = 0; i < n; i++) {
            readU16LE(in); readU16LE(in); readU16LE(in);
            res.add(readStrLE(in));
        }
        return res;
    }
    static int readU16LE(DataInputStream in) throws IOException {
        int a = in.readUnsignedByte(), b = in.readUnsignedByte();
        return a | (b << 8);
    }
    static String readStrLE(DataInputStream in) throws IOException {
        int len = in.readUnsignedByte();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < len; i++) sb.append((char) readU16LE(in));
        return sb.toString();
    }

    // ---- .rc container (an.java)
    static byte[] parseRc(byte[] raw, List<int[]> entries) throws IOException {
        DataInputStream in = new DataInputStream(new ByteArrayInputStream(raw));
        int magic = in.readUnsignedShort();          // BE u16, must be 21059 'RC'
        int ver = in.readUnsignedByte();
        int flags = in.readUnsignedByte();
        int little = (flags & 0x80) >> 7;
        if (magic != 21059 || ver != 1 || (flags & 0xF) != 1) throw new IOException("bad rc header");
        int d = readI32(in, little), e = readI32(in, little), count = readI32(in, little);
        int[] hashes = new int[count];
        for (int i = 0; i < count; i++) hashes[i] = readI32(in, little);
        int dataStart = 16 + count * 16;
        for (int i = 0; i < count; i++) {
            int off = readI32(in, little), len = readI32(in, little), extra = readI32(in, little);
            entries.add(new int[]{hashes[i], dataStart + off, len, extra});
        }
        return raw;
    }
    static int readI32(DataInputStream in, int little) throws IOException {
        int a = in.readUnsignedByte(), b = in.readUnsignedByte(), c = in.readUnsignedByte(), d = in.readUnsignedByte();
        if (little == 0) return (a << 24) | (b << 16) | (c << 8) | d;
        return a | (b << 8) | (c << 16) | (d << 24);
    }

    // ---- .s file (m.java)
    static class Func { String name; int frame; byte[][] blocks; }
    static class SFile {
        String[] imports; String[] varNames; int[] varVals; int stackSize;
        String[] poolB; String[] strings; Func[] funcs;
    }
    static SFile parseS(byte[] raw) throws IOException {
        DataInputStream in = new DataInputStream(new ByteArrayInputStream(raw));
        SFile s = new SFile();
        int n = in.readInt();
        s.imports = new String[n];
        for (int i = 0; i < n; i++) s.imports[i] = in.readUTF();
        n = in.readInt();
        s.varNames = new String[n]; s.varVals = new int[n];
        for (int i = 0; i < n; i++) { s.varNames[i] = in.readUTF(); s.varVals[i] = in.readInt(); }
        s.stackSize = in.readInt();
        n = in.readInt();
        s.poolB = new String[n];
        for (int i = 0; i < n; i++) s.poolB[i] = in.readUTF();
        n = in.readInt();
        s.strings = new String[n];
        for (int i = 0; i < n; i++) s.strings[i] = in.readUTF();
        n = in.readInt();
        s.funcs = new Func[n];
        for (int i = 0; i < n; i++) {
            Func f = new Func();
            f.name = in.readUTF();
            f.frame = in.readInt();
            int bc = in.readInt();
            f.blocks = new byte[bc][];
            for (int j = 0; j < bc; j++) {
                int len = in.readInt();
                f.blocks[j] = new byte[len];
                in.readFully(f.blocks[j]);
            }
            s.funcs[i] = f;
        }
        if (in.available() > 0) throw new IOException("trailing bytes: " + in.available());
        return s;
    }

    // ---- disassembler
    static void dump(SFile s, String name, PrintWriter pw) {
        pw.println("// " + name);
        pw.println("// stackSize=" + s.stackSize);
        if (s.imports.length > 0) pw.println("imports: " + Arrays.toString(s.imports));
        if (s.poolB.length > 0) pw.println("poolB: " + Arrays.toString(s.poolB));
        for (int i = 0; i < s.varNames.length; i++)
            pw.println("var[" + i + "] " + s.varNames[i] + " = " + s.varVals[i]);
        pw.println();
        for (Func f : s.funcs) {
            pw.println("function " + f.name + " (frame=" + f.frame + ", stmts=" + f.blocks.length + ") {");
            List<String> pend = new ArrayList<>();
            for (int j = 0; j < f.blocks.length; j++) {
                String txt;
                try { txt = stmt(s, f.blocks[j], pend); }
                catch (Exception e) { txt = "??? " + hex(f.blocks[j]) + " (" + e + ")"; pend.clear(); }
                pw.printf("  %4d: %s%n", j, txt);
            }
            pw.println("}");
            pw.println();
        }
    }

    static String hex(byte[] b) {
        StringBuilder sb = new StringBuilder();
        for (byte x : b) sb.append(String.format("%02x ", x));
        return sb.toString();
    }

    static class Cur { byte[] b; int p; Cur(byte[] b) { this.b = b; } }
    static int u8(Cur c) { return c.b[c.p++] & 0xFF; }
    static int u16(Cur c) { int v = ((c.b[c.p] & 0xFF) << 8) | (c.b[c.p + 1] & 0xFF); c.p += 2; return v; }

    // operand as in i.i()/i.j()/i.k()
    static String operand(SFile s, Cur c) {
        int t = u8(c);
        switch (t) {
            case 1: return "" + u16(c);
            case 2: return "<bool2>";
            case 3: return quote(s.strings[u16(c)]);
            case 4: return "stk[" + u16(c) + "]";
            case 5: { int i = u16(c); String d = dyn(s, c); return "stk[" + i + "+" + d + "]"; }
            case 6: { int i = u16(c); return "$" + (i < s.varNames.length ? s.varNames[i] : ("var" + i)); }
            case 7: { int i = u16(c); String d = dyn(s, c); return "$" + (i < s.varNames.length ? s.varNames[i] : ("var" + i)) + "[" + d + "]"; }
            case 8: case 20: return "loc[" + u16(c) + "]";
            case 9: { int i = u16(c); String d = dyn(s, c); return "loc[" + i + "+" + d + "]"; }
            case 10: { int m = u16(c); u8(c); int v = u16(c); return s.imports[m] + "::" + s.strings[v]; }
            case 11: { int m = u16(c); u8(c); int v = u16(c); String d = dyn(s, c); return s.strings[m] + "::" + s.strings[v] + "[" + d + "]"; }
            case 12: return "func#" + u16(c);
            case 15: return "RA";
            case 16: return "RB";
            case 17: return "RC";
            case 18: return "cmd:" + s.strings[u16(c)];
            case 19: return "@" + u16(c);
            default: return "<op?" + t + ">";
        }
    }
    static String dyn(SFile s, Cur c) {
        int t = u8(c);
        if (t == 15) return "RA";
        if (t == 16) return "RB";
        if (t == 17) return "RC";
        int n = u16(c);
        if (t == 1) return "" + n;
        if (t == 4) return "stk[" + n + "]";
        if (t == 6) return "$" + (n < s.varNames.length ? s.varNames[n] : ("var" + n));
        if (t == 8) return "loc[" + n + "]";
        return "<dyn?" + t + ":" + n + ">";
    }
    static String quote(String x) {
        return "\"" + x.replace("\n", "\\n") + "\"";
    }

    static String stmt(SFile s, byte[] block, List<String> pend) {
        Cur c = new Cur(block);
        int op = u8(c);
        String a, b, l;
        switch (op) {
            case 0: a = operand(s, c); b = operand(s, c); return a + " = " + b;
            case 1: a = operand(s, c); b = operand(s, c); return a + " += " + b;
            case 2: a = operand(s, c); b = operand(s, c); return a + " = " + a + " - " + b;
            case 3: a = operand(s, c); b = operand(s, c); return a + " *= " + b;
            case 4: a = operand(s, c); b = operand(s, c); return a + " = " + a + " / " + b;
            case 5: a = operand(s, c); b = operand(s, c); return a + " = " + a + " % " + b;
            case 7: a = operand(s, c); return a + " = ~" + a;
            case 8: a = operand(s, c); return a + "++";
            case 9: a = operand(s, c); return a + "--";
            case 10: a = operand(s, c); b = operand(s, c); return a + " &= " + b;
            case 11: a = operand(s, c); b = operand(s, c); return a + " |= " + b;
            case 12: a = operand(s, c); b = operand(s, c); return a + " ^= " + b;
            case 13: a = operand(s, c); return "~" + a + " (no store)";
            case 14: a = operand(s, c); b = operand(s, c); return a + " <<= " + b;
            case 15: a = operand(s, c); b = operand(s, c); return a + " >>= " + b;
            case 19: a = operand(s, c); pend.clear(); return "goto " + a.replace("@", "");
            case 20: a = operand(s, c); b = operand(s, c); l = operand(s, c); pend.clear(); return "if (" + a + " == " + b + ") goto " + l.replace("@", "");
            case 21: a = operand(s, c); b = operand(s, c); l = operand(s, c); pend.clear(); return "if (" + a + " != " + b + ") goto " + l.replace("@", "");
            case 22: a = operand(s, c); b = operand(s, c); l = operand(s, c); pend.clear(); return "if (" + a + " > " + b + ") goto " + l.replace("@", "");
            case 23: a = operand(s, c); b = operand(s, c); l = operand(s, c); pend.clear(); return "if (" + a + " < " + b + ") goto " + l.replace("@", "");
            case 24: a = operand(s, c); b = operand(s, c); l = operand(s, c); pend.clear(); return "if (" + a + " >= " + b + ") goto " + l.replace("@", "");
            case 25: a = operand(s, c); b = operand(s, c); l = operand(s, c); pend.clear(); return "if (" + a + " <= " + b + ") goto " + l.replace("@", "");
            case 26: a = operand(s, c); pend.add(a); return "push " + a;
            case 27: a = operand(s, c); return a + " = pop()";
            case 28: { a = operand(s, c); String args = String.join(", ", pend); pend.clear(); return "call " + a + "(" + args + ")"; }
            case 29: pend.clear(); return "return";
            case 30: { a = operand(s, c); String args = String.join(", ", pend); pend.clear(); return "api " + a.replace("cmd:", "") + "(" + args + ")"; }
            case 31: a = operand(s, c); return "sleep(" + a + " ms)";
            case 38: { a = operand(s, c); String args = String.join(", ", pend); pend.clear(); return "callx " + a + "(" + args + ")"; }
            case 6: case 16: case 17: case 18: case 32: return "nop(" + op + ")";
            default: return "UNKNOWN op " + op + " raw=" + hex(block);
        }
    }
}
