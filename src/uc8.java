import java.util.*;

public class uc8 {

    // HashMap to store character patterns
    private static Map<Character, String[]> patternMap = new HashMap<>();

    // Method to initialize patterns
    public static void loadPatterns() {
        patternMap.put('O', new String[]{
                "  OOOOO  ",
                " OO   OO ",
                " OO   OO ",
                " OO   OO ",
                " OO   OO ",
                " OO   OO ",
                "  OOOOO  "
        });

        patternMap.put('P', new String[]{
                " PPPPPP  ",
                " PP   PP ",
                " PP   PP ",
                " PPPPPP  ",
                " PP      ",
                " PP      ",
                " PP      "
        });

        patternMap.put('S', new String[]{
                "  SSSSS  ",
                " SS      ",
                " SS      ",
                "  SSSSS  ",
                "      SS ",
                "      SS ",
                "  SSSSS  "
        });
    }

    // Method to get pattern of a character
    public static String[] getPattern(char ch) {
        return patternMap.get(ch);
    }

    // Method to print message
    public static void printMessage(String message) {
        int height = 7;

        for (int i = 0; i < height; i++) {
            for (char ch : message.toCharArray()) {
                System.out.print(getPattern(ch)[i] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        loadPatterns();
        printMessage("OOPS");
    }
}