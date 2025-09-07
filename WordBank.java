import java.io.*;
import java.util.*;

public class WordBank {
    public static Map<String, List<String>> getWords(String filename) throws IOException {
        Map<String, List<String>> levels = new HashMap<>();
        levels.put("Easy", new ArrayList<>());
        levels.put("Medium", new ArrayList<>());
        levels.put("Hard", new ArrayList<>());

        BufferedReader br = new BufferedReader(new FileReader(filename));
        String line;
        while ((line = br.readLine()) != null) {
            String[] parts = line.split(" ");
            if (parts.length == 2) {
                levels.get(parts[1]).add(parts[0]);
            }
        }
        br.close();
        return levels;
    }
}
