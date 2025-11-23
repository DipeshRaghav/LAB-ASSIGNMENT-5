import java.io.*;
import java.util.*;
public class FileUtil {
    public static List<String> readLines(String path) throws IOException {
        List<String> lines = new ArrayList<>();
        File f = new File(path);
        if (!f.exists()) return lines;
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) lines.add(line);
        }
        return lines;
    }
    public static void writeLines(String path, List<String> lines) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path))) {
            for (String l: lines) bw.write(l + System.lineSeparator());
        }
    }
}
