public class OopsBannerAppUC5 {

    public static void main(String[] args) {

        System.out.println("=== OOPS Banner App - UC5 - Inline Array Initialization ===\n");

        // =============================================
        // UC5 Key Improvement:
        // Array declaration + initialization + String.join()
        // ALL combined in ONE single statement
        // No separate population statements needed
        // =============================================

        String[] bannerLines = {
            String.join("  ", " *** ", "**** ", "***  ", " *** "),  // Row 1
            String.join("  ", "*   *", "*   *", "*    ", "*    "),  // Row 2
            String.join("  ", "*   *", "**** ", "**   ", " **  "),  // Row 3
            String.join("  ", "*   *", "*  * ", "*    ", "   * "),  // Row 4
            String.join("  ", " *** ", "*   *", "***  ", "***  ")   // Row 5
        };

        // =============================================
        // Print using enhanced for-loop (retained from UC4)
        // =============================================

        for (String line : bannerLines) {
            System.out.println(line);
        }

        System.out.println("\n=== UC5 Complete ===");
    }
}
