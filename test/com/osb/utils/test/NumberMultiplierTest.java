package com.osb.utils.test;

import com.osb.utils.NumberMultiplier;

public class NumberMultiplierTest {

    public static void main(String[] args) {
        System.out.println("=== PRUEBAS NUMBER MULTIPLIER PARA OSB ===\n");

        int testsPassed = 0;
        int totalTests = 0;

        // Test 1: Multiplicación básica
        totalTests++;
        try {
            String[] test1 = { "1.5", "2.25", "3.1" };
            String result1 = NumberMultiplier.multiplyDecimalNumbers(test1);
            boolean passed = result1.equals("10.4625");
            System.out.println("Test 1 [1.5 * 2.25 * 3.1]: " + result1 +
                    " - " + (passed ? "✓" : "✗"));
            if (passed)
                testsPassed++;
        } catch (Exception e) {
            System.out.println("Test 1 ERROR: " + e.getMessage());
        }

        // Test 2: Números enteros
        totalTests++;
        try {
            String[] test2 = { "2", "3", "4" };
            String result2 = NumberMultiplier.multiplyDecimalNumbers(test2);
            boolean passed = result2.equals("30");
            System.out.println("Test 2 [2 * 3 * 4]: " + result2 +
                    " - " + (passed ? "✓" : "✗"));
            if (passed)
                testsPassed++;
        } catch (Exception e) {
            System.out.println("Test 2 ERROR: " + e.getMessage());
        }

        // Test 3: Números pequeños
        totalTests++;
        try {
            String[] test3 = { "0.1", "0.2", "0.3" };
            String result3 = NumberMultiplier.multiplyDecimalNumbers(test3);
            boolean passed = result3.equals("0.006");
            System.out.println("Test 3 [0.1 * 0.2 * 0.3]: " + result3 +
                    " - " + (passed ? "✓" : "✗"));
            if (passed)
                testsPassed++;
        } catch (Exception e) {
            System.out.println("Test 3 ERROR: " + e.getMessage());
        }

        // Test 4: String con comas
        totalTests++;
        try {
            String test4 = "1.25, 2.5, 0.8";
            String result4 = NumberMultiplier.multiplyDecimalNumbers(test4);
            boolean passed = result4.equals("2.5");
            System.out.println("Test 4 [1.25 * 2.5 * 0.8]: " + result4 +
                    " - " + (passed ? "✓" : "✗"));
            if (passed)
                testsPassed++;
        } catch (Exception e) {
            System.out.println("Test 4 ERROR: " + e.getMessage());
        }

        // Test 5: Con ceros al final
        totalTests++;
        try {
            String[] test5 = { "1.500", "2.000", "3.00" };
            String result5 = NumberMultiplier.multiplyDecimalNumbers(test5);
            boolean passed = result5.equals("9");
            System.out.println("Test 5 [1.500 * 2.000 * 3.00]: " + result5 +
                    " - " + (passed ? "✓" : "✗"));
            if (passed)
                testsPassed++;
        } catch (Exception e) {
            System.out.println("Test 5 ERROR: " + e.getMessage());
        }

        // Test 6: Caso vacío
        totalTests++;
        try {
            String[] test6 = {};
            String result6 = NumberMultiplier.multiplyDecimalNumbers(test6);
            boolean passed = result6.equals("0");
            System.out.println("Test 6 [Array vacío]: " + result6 +
                    " - " + (passed ? "✓" : "✗"));
            if (passed)
                testsPassed++;
        } catch (Exception e) {
            System.out.println("Test 6 ERROR: " + e.getMessage());
        }

        // Test 7: Números negativos
        totalTests++;
        try {
            String[] test7 = { "-2", "3.5" };
            String result7 = NumberMultiplier.multiplyDecimalNumbers(test7);
            boolean passed = result7.equals("-7");
            System.out.println("Test 7 [-2 * 3.5]: " + result7 +
                    " - " + (passed ? "✓" : "✗"));
            if (passed)
                testsPassed++;
        } catch (Exception e) {
            System.out.println("Test 7 ERROR: " + e.getMessage());
        }

        System.out.println("\n=== RESUMEN ===");
        System.out.println("Tests pasados: " + testsPassed + "/" + totalTests);
        System.out.println("Porcentaje: " + (testsPassed * 100 / totalTests) + "%");

        if (testsPassed == totalTests) {
            System.out.println("¡TODOS LOS TESTS PASARON! ✅");
        } else {
            System.out.println("ALGUNOS TESTS FALLARON ❌");
            System.exit(1);
        }
    }
}
