import java.util.*;

public class Act5 {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Paste your text (finish with a blank line):");
        StringBuilder sb = new StringBuilder();
        
        while (true) {
            String line = scanner.nextLine();
            if (line.trim().isEmpty()) break;
            if (sb.length() > 0) sb.append(" ");
            sb.append(line);
        }
        
        String text = sb.toString();

        if (text.isEmpty()) {
            System.out.println("No text provided.");
            return;
        }

        
        String normalized = text.toLowerCase().replaceAll("[^a-z0-9'\\s]", " ");

        
        String[] tokens = normalized.trim().split("\\s+");

        
        Map<String, Integer> freq = new LinkedHashMap<>(); // preserves insertion order
        int totalWords = 0;
        for (String t : tokens) {
            if (t.isEmpty()) continue;
            
            t = t.replaceAll("^'+|'+$", "");
            if (t.isEmpty()) continue;
            totalWords++;
            freq.put(t, freq.getOrDefault(t, 0) + 1);
        }

        if (totalWords == 0) {
            System.out.println("No valid words found.");
            return;
        }

        
        String mostFrequent = null;
        int maxCount = 0;
        for (Map.Entry<String, Integer> e : freq.entrySet()) {
            if (e.getValue() > maxCount) {
                mostFrequent = e.getKey();
                maxCount = e.getValue();
            }
        }
        
        
        StringBuilder uniqueSb = new StringBuilder();
        for (String w : freq.keySet()) {
            if (uniqueSb.length() > 0) uniqueSb.append(" ");
            uniqueSb.append(w);
        }
        String uniqueWords = uniqueSb.toString();

        
        System.out.println();
        
        System.out.println("Results");
        System.out.println("Total words: " + totalWords);
        System.out.println("Most frequent word: " + mostFrequent + " (used " + maxCount + " times)");
        System.out.println("Unique words string:");
        System.out.println(uniqueWords);
        
        scanner.close();
    }
}