public class OopsBannerAppUC4 {

    // Static method: builds one banner line using String.join() (retained from UC3)
    public static String buildBannerLine(String separator, String... parts) {
        return String.join(separator, parts);
    }

    public static void main(String[] args) {

        System.out.println("=== OOPS Banner App - UC4 - String Array + Loop ===\n");

        // =============================================
        // Store all banner lines in a String array
        // Each element = one row of the OOPS banner
        // Built using String.join() from UC3
        // =============================================

        String[] bannerLines = {
            buildBannerLine("  ", " *** ", "**** ", "***  ", " *** "),   // Row 1
            buildBannerLine("  ", "*   *", "*   *", "*    ", "*    "),   // Row 2
            buildBannerLine("  ", "*   *", "**** ", "**   ", " **  "),   // Row 3
            buildBannerLine("  ", "*   *", "*  * ", "*    ", "   * "),   // Row 4
            buildBannerLine("  ", " *** ", "*   *", "***  ", "***  ")    // Row 5
        };

        // =============================================
        // Print banner using enhanced for-loop
        // No repetitive individual print statements
        // =============================================

        for (String line : bannerLines) {
            System.out.println(line);
        }

        System.out.println("\n=== UC4 Complete ===");
    }
}
