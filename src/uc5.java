public class OOPSBanner {

    public static void main(String[] args) {

        // Declare and initialize in a single statement using array literal
        String[] banner = {
                String.join(" ", "  *****  ", "  *****  ", " ******  ", "  *****  "),
                String.join(" ", " *     * ", " *     * ", " *     * ", " *     * "),
                String.join(" ", "*       *", "*       *", " *     * ", " *       "),
                String.join(" ", "*       *", "*       *", " ******  ", "  *****  "),
                String.join(" ", "*       *", "*       *", " *       ", "       * "),
                String.join(" ", " *     * ", " *     * ", " *       ", " *     * "),
                String.join(" ", "  *****  ", "  *****  ", " *       ", "  *****  ")
        };

        // for-each loop to print banner
        for (String line : banner) {
            System.out.println(line);
        }
    }
}