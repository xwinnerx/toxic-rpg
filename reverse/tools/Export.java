import java.io.*;
import java.nio.file.*;
import java.util.*;

/**
 * Export.java (F1-S0) — decode + VALIDATE the untooled binary formats (BLAY tilemap
 * layers, BSET tilesets) against FORMATS.md across every file, and export a sample
 * map's layers to JSON for the Dart loader to validate against.
 *
 * Ground truth: w.java (BLAY) and ag.java (BSET). Endianness per FORMATS.md:
 *   magic = big-endian i32; all numeric payload fields = little-endian.
 *
 * Usage: java Export.java <jarDir> <outDir>
 */
public class Export {
    static int errors = 0, layCount = 0, setCount = 0, sprxCount = 0;

    public static void main(String[] args) throws Exception {
        Path jar = Paths.get(args[0]);
        Path out = Paths.get(args[1]);
        Files.createDirectories(out);
        Path mapDir = jar.resolve("map");

        System.out.println("=== BLAY (.lay) validation ===");
        List<Path> lays = findByExt(jar, ".lay");
        for (Path p : lays) validateBlay(p);

        System.out.println("\n=== BSET (.set) validation ===");
        for (Path p : findByExt(jar, ".set")) validateBset(p);

        System.out.println("\n=== SPRX (.sprite) validation ===");
        for (Path p : findByExt(jar, ".sprite")) validateSprx(p);
        // golden vector for the boot logo sprite
        Path logo = jar.resolve("logoSecond.sprite");
        if (Files.exists(logo)) {
            Files.writeString(out.resolve("logoSecond.sprite.json"), sprxToJson(logo));
            System.out.println("  wrote logoSecond.sprite.json");
        }

        // Export one sample map's layers to JSON as a golden vector
        System.out.println("\n=== sample export ===");
        Path sample = mapDir.resolve("emd-dyrd");
        if (Files.isDirectory(sample)) {
            for (Path p : findByExt(sample, ".lay")) {
                String json = blayToJson(p);
                Path o = out.resolve(p.getFileName().toString().replace(".lay", ".lay.json"));
                Files.writeString(o, json);
                System.out.println("  wrote " + o.getFileName());
            }
        }

        System.out.printf("%n=== SUMMARY: %d .lay, %d .set, %d .sprite decoded, %d error(s) ===%n",
                layCount, setCount, sprxCount, errors);
        if (errors == 0)
            System.out.println("FORMATS.md BLAY+BSET+SPRX spec VALIDATED against all files.");
    }

    // ---- BLAY ----
    static void validateBlay(Path f) throws IOException {
        try (DataInputStream in = open(f)) {
            long size = Files.size(f);
            int magic = in.readInt();               // big-endian
            if (magic != 0x424C4159) { err(f, "bad magic " + hex(magic)); return; }
            int ver = in.readUnsignedByte();
            if (ver != 3) { err(f, "version " + ver + " != 3"); return; }
            int tileW = u16le(in), tileH = u16le(in), cols = u16le(in), rows = u16le(in);
            long expect = 4 + 1 + 8 + (long) cols * rows * 2;
            if (size != expect) { err(f, "size " + size + " != expected " + expect
                    + " (cols=" + cols + " rows=" + rows + ")"); return; }
            // read all cells to confirm no EOF
            for (int i = 0; i < cols * rows; i++) u16le(in);
            layCount++;
            System.out.printf("  OK %-28s %dx%d tiles %dx%d px%n",
                    f.getParent().getFileName() + "/" + f.getFileName(), cols, rows, tileW, tileH);
        }
    }

    static String blayToJson(Path f) throws IOException {
        try (DataInputStream in = open(f)) {
            in.readInt(); in.readUnsignedByte();
            int tileW = u16le(in), tileH = u16le(in), cols = u16le(in), rows = u16le(in);
            int[] cells = new int[cols * rows];
            for (int i = 0; i < cells.length; i++) cells[i] = u16le(in);
            StringBuilder sb = new StringBuilder();
            sb.append("{\"format\":\"BLAY\",\"tileW\":").append(tileW)
              .append(",\"tileH\":").append(tileH).append(",\"cols\":").append(cols)
              .append(",\"rows\":").append(rows).append(",\"cells\":[");
            for (int i = 0; i < cells.length; i++) {
                if (i > 0) sb.append(',');
                sb.append(cells[i]);
            }
            sb.append("],\"decode\":\"tile=(c&0x1FF)-1, flags=(c>>9)&7, tileset=((c>>12)&0xF)-1\"}");
            return sb.toString();
        }
    }

    // ---- BSET ----
    static void validateBset(Path f) throws IOException {
        try (DataInputStream in = open(f)) {
            int magic = in.readInt();
            if (magic != 0x42534554) { err(f, "bad magic " + hex(magic)); return; }
            int ver = in.readUnsignedByte();
            if (ver != 1) { err(f, "version " + ver + " != 1"); return; }
            // ag.java field order: n2=tileW(this.b) n3=tileH(this.c) n4=cols(this.d) n5(this.e) then i32 tileCount
            int tileW = u16le(in), tileH = u16le(in), cols = u16le(in), n5 = u16le(in);
            int tileCount = i32le(in);
            for (int i = 0; i < tileCount; i++) {
                in.readUnsignedByte(); in.readUnsignedByte(); in.readUnsignedByte();
                in.readUnsignedByte(); in.readUnsignedByte();          // 5 attr bytes
                int sub = in.readUnsignedByte();
                for (int j = 0; j < sub; j++) i32le(in);
            }
            int trailing = 0; while (in.read() >= 0) trailing++;
            setCount++;
            int rows = cols > 0 ? (tileCount + cols - 1) / cols : 0;
            String sheetChk = (cols * rows >= tileCount && cols * (rows - 1) < tileCount) ? "" : " [?grid]";
            System.out.printf("  OK %-16s %d tiles, tile %dx%d px, cols=%d n5=%d -> ~%d rows%s%s%n",
                    f.getFileName(), tileCount, tileW, tileH, cols, n5, rows, sheetChk,
                    trailing == 0 ? "" : "  [WARN " + trailing + " trailing bytes]");
        }
    }

    // ---- SPRX (.sprite) — BIG-ENDIAN (ac.java, DataInputStream) ----
    static void validateSprx(Path f) throws IOException {
        try (DataInputStream in = open(f)) {
            int magic = in.readInt();
            if (magic != 0x53505258) { err(f, "bad magic " + hex(magic)); return; }
            int ver = in.readUnsignedByte();
            if (ver != 34) { err(f, "version " + ver + " != 34"); return; }
            int flags = in.readUnsignedByte();
            if ((flags & 1) != 1) { err(f, "flags bit0 not set"); return; }
            boolean noMods = (flags & 2) != 0;
            int modCount = in.readInt();
            if (!noMods) for (int i = 0; i < modCount; i++) for (int k = 0; k < 4; k++) in.readShort();
            int frameCount = in.readInt();
            for (int i = 0; i < frameCount; i++) {
                int n7 = in.readInt(), n8 = in.readInt(), n9 = in.readInt();
                for (int k = 0; k < 4; k++) in.readShort();
                for (int j = 0; j < n7; j++) for (int k = 0; k < 4; k++) in.readShort();
                for (int j = 0; j < n8; j++) for (int k = 0; k < 4; k++) in.readShort();
                for (int j = 0; j < n9; j++) for (int k = 0; k < 2; k++) in.readShort();
            }
            int animCount = in.readInt();
            for (int i = 0; i < animCount; i++) {
                int n10 = in.readInt(); int type = in.readUnsignedByte(); in.readInt();
                int per = (type == 1) ? 2 : 1;
                for (int j = 0; j < n10; j++) for (int k = 0; k < per; k++) in.readShort();
            }
            int trailing = 0; while (in.read() >= 0) trailing++;
            sprxCount++;
            System.out.printf("  OK %-26s mods=%-3d frames=%-3d anims=%-3d%s%n",
                    f.getParent().getFileName() + "/" + f.getFileName(),
                    modCount, frameCount, animCount,
                    trailing == 0 ? "" : "  [WARN " + trailing + " trailing]");
        }
    }

    static String sprxToJson(Path f) throws IOException {
        try (DataInputStream in = open(f)) {
            in.readInt(); in.readUnsignedByte();
            int flags = in.readUnsignedByte();
            boolean noMods = (flags & 2) != 0;
            int modCount = in.readInt();
            StringBuilder sb = new StringBuilder();
            sb.append("{\"format\":\"SPRX\",\"flags\":").append(flags)
              .append(",\"moduleCount\":").append(modCount).append(",\"modules\":[");
            for (int i = 0; i < modCount; i++) {
                if (noMods) break;
                if (i > 0) sb.append(',');
                sb.append('[').append(in.readShort()).append(',').append(in.readShort())
                  .append(',').append(in.readShort()).append(',').append(in.readShort()).append(']');
            }
            int frameCount = in.readInt();
            sb.append("],\"frameCount\":").append(frameCount).append(",\"frames\":[");
            for (int i = 0; i < frameCount; i++) {
                int n7 = in.readInt(), n8 = in.readInt(), n9 = in.readInt();
                if (i > 0) sb.append(',');
                sb.append("{\"g\":[").append(n7).append(',').append(n8).append(',').append(n9)
                  .append("],\"box\":[").append(in.readShort()).append(',').append(in.readShort())
                  .append(',').append(in.readShort()).append(',').append(in.readShort()).append("],\"parts\":[");
                for (int j = 0; j < n7; j++) {
                    if (j > 0) sb.append(',');
                    sb.append('[').append(in.readShort()).append(',').append(in.readShort())
                      .append(',').append(in.readShort()).append(',').append(in.readShort()).append(']');
                }
                sb.append("]}");
                for (int j = 0; j < n8; j++) for (int k = 0; k < 4; k++) in.readShort();
                for (int j = 0; j < n9; j++) for (int k = 0; k < 2; k++) in.readShort();
            }
            int animCount = in.readInt();
            sb.append("],\"animCount\":").append(animCount).append(",\"anims\":[");
            for (int i = 0; i < animCount; i++) {
                int n10 = in.readInt(); int type = in.readUnsignedByte(); int param = in.readInt();
                if (i > 0) sb.append(',');
                sb.append("{\"count\":").append(n10).append(",\"type\":").append(type)
                  .append(",\"param\":").append(param).append(",\"refs\":[");
                for (int j = 0; j < n10; j++) {
                    if (j > 0) sb.append(',');
                    if (type == 1) sb.append('[').append(in.readShort()).append(',').append(in.readShort()).append(']');
                    else sb.append(in.readShort());
                }
                sb.append("]}");
            }
            return sb.append("]}").toString();
        }
    }

    // ---- helpers (little-endian per FORMATS.md) ----
    static DataInputStream open(Path f) throws IOException {
        return new DataInputStream(new BufferedInputStream(Files.newInputStream(f)));
    }
    static int u16le(DataInputStream in) throws IOException {
        int a = in.readUnsignedByte(), b = in.readUnsignedByte();
        return a | (b << 8);
    }
    static int i32le(DataInputStream in) throws IOException {
        int a = in.readUnsignedByte(), b = in.readUnsignedByte(),
            c = in.readUnsignedByte(), d = in.readUnsignedByte();
        return a | (b << 8) | (c << 16) | (d << 24);
    }
    static List<Path> findByExt(Path root, String ext) throws IOException {
        List<Path> l = new ArrayList<>();
        try (var s = Files.walk(root)) {
            s.filter(p -> p.toString().endsWith(ext)).sorted().forEach(l::add);
        }
        return l;
    }
    static void err(Path f, String msg) { errors++; System.out.println("  ERR " + f + " : " + msg); }
    static String hex(int n) { return "0x" + Integer.toHexString(n); }
}
