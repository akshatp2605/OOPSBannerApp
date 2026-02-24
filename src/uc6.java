public class OOPSBanner {

    // Method to build O
    static String buildO(int row) {
        String[] O = {
                "  *****  ",
                " *     * ",
                "*       *",
                "*       *",
                "*       *",
                " *     * ",
                "  *****  "
        };
        return O[row];
    }

    // Method to build P
    static String buildP(int row) {
        String[] P = {
                " ******  ",
                " *     * ",
                " *     * ",
                " ******  ",
                " *       ",
                " *       ",
                " *       "
        };
        return P[row];
    }

    // Method to build S
    static String buildS(int row) {
        String[] S = {
                "  *****  ",
                " *     * ",
                " *       ",
                "  *****  ",
                "       * ",
                " *     * ",
                "  *****  "
        };
        return S[row];
    }

    public static void main(String[] args) {

        // Array declaration with method calls
        String[] banner = {
                String.join(" ", buildO(0), buildO(0), buildP(0), buildS(0)),
                String.join(" ", buildO(1), buildO(1), buildP(1), buildS(1)),
                String.join(" ", buildO(2), buildO(2), buildP(2), buildS(2)),
                String.join(" ", buildO(3), buildO(3), buildP(3), buildS(3)),
                String.join(" ", buildO(4), buildO(4), buildP(4), buildS(4)),
                String.join(" ", buildO(5), buildO(5), buildP(5), buildS(5)),
                String.join(" ", buildO(6), buildO(6), buildP(6), buildS(6))
        };

        // Enhanced for loop to print
        for (String line : banner) {
            System.out.println(line);
        }
    }
}