public class OopsBannerAppUC3 {

    // Static method to build each banner line using String.join()
    public static String buildLine(String... parts) {
        return String.join("", parts);
    }

    public static void main(String[] args) {

        // =============================================
        // OOPS Banner - UC3 - String Join Approach
        // =============================================

        // --- O ---
        String oLine1 = buildLine("  ", "***", "  ", "***", "  ", "***", "  ", "***");
        String oLine2 = buildLine("  ", "*  ", "  ", "   ", "  ", "   ", "  ", "  *");
        String oLine3 = buildLine("  ", "*  ", "  ", "   ", "  ", "   ", "  ", "  *");
        String oLine4 = buildLine("  ", "***", "  ", "***", "  ", "***", "  ", "***");

        // --- O ---
        String o2Line1 = buildLine(" ", "****");
        String o2Line2 = buildLine(" ", "*   ", "*");
        String o2Line3 = buildLine(" ", "*   ", "*");
        String o2Line4 = buildLine(" ", "****");

        // --- P ---
        String pLine1 = buildLine("***");
        String pLine2 = buildLine("*  ", "*");
        String pLine3 = buildLine("***");
        String pLine4 = buildLine("*");

        // --- S ---
        String sLine1 = buildLine(" ", "****");
        String sLine2 = buildLine(" ", "*");
        String sLine3 = buildLine("  ", "***");
        String sLine4 = buildLine("    ", "*");
        String sLine5 = buildLine(" ", "****");

        // =============================================
        // Print OOPS Banner - Line by Line
        // =============================================

        System.out.println("=== OOPS Banner - UC3 (String.join() Method) ===\n");

        // Row 1 of each letter
        System.out.println(String.join("   ", " ****", "****", "***", " *** "));
        // Row 2
        System.out.println(String.join("   ", "*    ", "*  *", "*  ", "*    "));
        // Row 3
        System.out.println(String.join("   ", "*    ", "*  *", "** ", " **  "));
        // Row 4
        System.out.println(String.join("   ", "*    ", "*  *", "*  ", "   * "));
        // Row 5
        System.out.println(String.join("   ", " ****", "****", "*  ", "***  "));

        System.out.println("\n=== Banner Rendered Successfully ===");
    }
}