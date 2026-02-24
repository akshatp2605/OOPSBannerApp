import java.util.*;

public class uc3 {

    static Map<Character, String[]> map = new HashMap<>();

    static {
        map.put('O', new String[]{
                "  *****  ",
                " *     * ",
                "*       *",
                "*       *",
                "*       *",
                " *     * ",
                "  *****  "
        });

        map.put('P', new String[]{
                " ******  ",
                " *     * ",
                " *     * ",
                " ******  ",
                " *       ",
                " *       ",
                " *       "
        });

        map.put('S', new String[]{
                "  *****  ",
                " *     * ",
                " *       ",
                "  *****  ",
                "       * ",
                " *     * ",
                "  *****  "
        });
    }

    public static void main(String[] args) {

        String text = "OOPS";

        for (int row = 0; row < 7; row++) {

            List<String> segments = new ArrayList<>();

            for (char ch : text.toCharArray()) {

                if (map.containsKey(ch)) {
                    segments.add(map.get(ch)[row]);
                } else {
                    segments.add("         "); // 9 spaces
                }
            }

            String line = String.join(" ", segments);
            System.out.println(line);
        }
    }
}