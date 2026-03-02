class CharacterPatternMap {
    private char character;
    private String[] pattern;

    // Constructor
    public CharacterPatternMap(char character, String[] pattern) {
        this.character = character;
        this.pattern = pattern;
    }

    // Getter methods
    public char getCharacter() {
        return character;
    }

    public String[] getPattern() {
        return pattern;
    }
}

public class uc7 {

    // Create and initialize character patterns
    public static CharacterPatternMap[] createCharacterPatternMaps() {

        CharacterPatternMap[] charMaps = new CharacterPatternMap[4];

        charMaps[0] = new CharacterPatternMap('O', new String[]{
                "  OOOOO  ",
                " OO   OO ",
                " OO   OO ",
                " OO   OO ",
                " OO   OO ",
                " OO   OO ",
                "  OOOOO  "
        });

        charMaps[1] = new CharacterPatternMap('P', new String[]{
                " PPPPPP  ",
                " PP   PP ",
                " PP   PP ",
                " PPPPPP  ",
                " PP      ",
                " PP      ",
                " PP      "
        });

        charMaps[2] = new CharacterPatternMap('S', new String[]{
                "  SSSSS  ",
                " SS      ",
                " SS      ",
                "  SSSSS  ",
                "      SS ",
                "      SS ",
                "  SSSSS  "
        });

        // Space pattern
        charMaps[3] = new CharacterPatternMap(' ', new String[]{
                "         ",
                "         ",
                "         ",
                "         ",
                "         ",
                "         ",
                "         "
        });

        return charMaps;
    }

    // Retrieve pattern for a given character
    public static String[] getCharacterPattern(char ch, CharacterPatternMap[] charMaps) {
        for (CharacterPatternMap map : charMaps) {
            if (map.getCharacter() == ch) {
                return map.getPattern();
            }
        }
        return null; // if character not found
    }

    // Print banner message
    public static void printMessage(String message, CharacterPatternMap[] charMaps) {
        int height = 7;

        for (int i = 0; i < height; i++) {
            for (char ch : message.toCharArray()) {
                String[] pattern = getCharacterPattern(ch, charMaps);
                if (pattern != null) {
                    System.out.print(pattern[i] + " ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {

        CharacterPatternMap[] charMaps = createCharacterPatternMaps();

        printMessage("OOPS", charMaps);
    }
}