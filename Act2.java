
public class Act2 {
    public static void main(String[] args) {
        
        String[] items = {
            "  Adriane Avila Cuanico  ",
            "Jasper",
            "  pineapple ",
            "An apple a day",
            "learning Java"
        };

        
        String target = "Cuanico";

        System.out.println("Exploring string methods for target substring: \"" + target + "\"\n");

        for (String raw : items) {
            
            String trimmed = raw.trim();

            
            String upper = trimmed.toUpperCase();
            String lower = trimmed.toLowerCase();

            
            int firstPos = lower.indexOf(target.toLowerCase());

            
            System.out.println("\nOriginal     : \"" + raw + "\"");
            System.out.println("\nTrimmed      : \"" + trimmed + "\"");
            System.out.println("\nUppercase    : \"" + upper + "\"");
            System.out.println("\nLowercase    : \"" + lower + "\"");
            System.out.println("\nPosition of \"" + target + "\" : " + firstPos);
            
        }
    }
}