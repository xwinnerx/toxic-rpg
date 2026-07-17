import java.io.*;
import java.nio.file.*;
import java.util.*;

/** Dump .eve (event cells) and .obj (spawns) of all maps. */
public class EveDump {
    public static void main(String[] args) throws Exception {
        Path mapDir = Paths.get(args[0]);
        for (Path d : sorted(mapDir)) {
            if (!Files.isDirectory(d)) continue;
            for (Path f : sorted(d)) {
                String fn = f.getFileName().toString();
                if (fn.endsWith(".eve")) dumpEve(d.getFileName() + "/" + fn, f);
            }
        }
        for (Path d : sorted(mapDir)) {
            if (!Files.isDirectory(d)) continue;
            for (Path f : sorted(d)) {
                String fn = f.getFileName().toString();
                if (fn.endsWith(".obj")) dumpObj(d.getFileName() + "/" + fn, f);
            }
        }
    }
    static List<Path> sorted(Path p) throws IOException {
        List<Path> l = new ArrayList<>();
        for (Path x : Files.newDirectoryStream(p)) l.add(x);
        l.sort(Comparator.comparing(Path::toString));
        return l;
    }
    static void dumpEve(String label, Path f) throws IOException {
        DataInputStream in = new DataInputStream(new BufferedInputStream(Files.newInputStream(f)));
        int magic = in.readInt();
        if (magic != 0x42455645) { System.out.println(label + ": bad magic " + Integer.toHexString(magic)); return; }
        in.readUnsignedByte();
        int n = u16(in);
        System.out.println("EVE " + label + " (" + n + " events)");
        for (int i = 0; i < n; i++) {
            int id = u16(in), x = u16(in), y = u16(in);
            String s = str(in);
            System.out.printf("  id=%d tile=(%d,%d) script=%s%n", id, x, y, s);
        }
    }
    static void dumpObj(String label, Path f) throws IOException {
        DataInputStream in = new DataInputStream(new BufferedInputStream(Files.newInputStream(f)));
        int magic = in.readInt();
        if (magic != 0x424F424A) { System.out.println(label + ": bad magic"); return; }
        in.readUnsignedByte();
        int n = u16(in);
        System.out.println("OBJ " + label + " (" + n + " objects)");
        for (int i = 0; i < n; i++) {
            int type = in.readUnsignedByte();
            int sub = in.readUnsignedByte();
            int x = u16(in), y = u16(in);
            String s = str(in);
            int id = i32le(in);
            System.out.printf("  type=%d sub=%d pos=(%d,%d) id=%d param=%s%n", type, sub, x, y, id, s);
        }
    }
    static int u16(DataInputStream in) throws IOException {
        int a = in.readUnsignedByte(), b = in.readUnsignedByte();
        return a | (b << 8);
    }
    static int i32le(DataInputStream in) throws IOException {
        int a = in.readUnsignedByte(), b = in.readUnsignedByte(), c = in.readUnsignedByte(), d = in.readUnsignedByte();
        return a | (b << 8) | (c << 16) | (d << 24);
    }
    static String str(DataInputStream in) throws IOException {
        int len = in.readUnsignedByte();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < len; i++) sb.append((char) u16(in));
        return sb.toString();
    }
}
