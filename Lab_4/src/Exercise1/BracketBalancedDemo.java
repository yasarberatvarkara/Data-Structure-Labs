/*
 * CENG201 - Lab 4
 * Student Name: Yaşar Berat Varkara
 * Student ID: 230446011
 * Lab Date: 24.12.2026
 * Original solution credit: see README.md
 */
package Exercise1;

public class BracketBalancedDemo {

    public static void main(String[] args) {

        String[] expressions = {
                "[{()}]",
                "[()()]{}",
                "([]",
                "([{]})",
                "abc{defg(ijk)l[mn]op}qr",
                "a(bc)def]"
        };

        System.out.println("========== BALANCED BRACKET TEST ==========");
        for (String expression : expressions) {
            boolean result = BalancedBrackets.isBalanced(expression);
            System.out.println("Input: " + expression + " -> Output: " + result);
        }
    }
}
