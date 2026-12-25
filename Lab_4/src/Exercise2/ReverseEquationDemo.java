/*
 * CENG201 - Lab 4
 * Student Name: Yaşar Berat Varkara
 * Student ID: 230446011
 * Lab Date: 24.12.2026
 * Original solution credit: see README.md
 */
package Exercise2;

public class ReverseEquationDemo {

    public static void main(String[] args) {

        String[] equations = {
                "20-3+5*2",
                "5+2*56-2/4",
                "123+45*6",
                "100/25-7"
        };

        for (String equation : equations) {
            String reversed = EquationReverser.reverseEquation(equation);
            System.out.println("Input:  " + equation);
            System.out.println("Output: " + reversed);
            System.out.println();
        }
    }
}
