public class OOPSBanner {

    public static void main(String[] args) {

        String[] banner = new String[]{

                String.join(" ",
                        "  *****  ",   // O
                        "  *****  ",   // O
                        " ******  ",   // P
                        "  *****  "    // S
                ),

                String.join(" ",
                        " *     * ",
                        " *     * ",
                        " *     * ",
                        " *     * "
                ),

                String.join(" ",
                        "*       *",
                        "*       *",
                        " *     * ",
                        " *       "
                ),

                String.join(" ",
                        "*       *",
                        "*       *",
                        " ******  ",
                        "  *****  "
                ),

                String.join(" ",
                        "*       *",
                        "*       *",
                        " *       ",
                        "       * "
                ),

                String.join(" ",
                        " *     * ",
                        " *     * ",
                        " *       ",
                        " *     * "
                ),

                String.join(" ",
                        "  *****  ",
                        "  *****  ",
                        " *       ",
                        "  *****  "
                )
        };

        // for-each loop to print
        for (String line : banner) {
            System.out.println(line);
        }
    }
}