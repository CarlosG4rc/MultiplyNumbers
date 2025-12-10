package com.osb.utils;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase utilitaria para multiplicación precisa de números decimales en OSB
 */
public class NumberMultiplier {
    
    private static final BigInteger BIGINT_ONE = BigInteger.ONE;
    private static final BigInteger BIGINT_ZERO = BigInteger.ZERO;
    
    /**
     * Método principal para multiplicación de decimales
     */
    public static String multiplyDecimalNumbers(String[] numbersArray) {
        // Validación básica
        if (numbersArray == null || numbersArray.length == 0) {
            return "0";
        }
        
        List<ProcessedNumber> processedNumbers = new ArrayList<>();
        
        for (String numStr : numbersArray) {
            if (numStr == null || numStr.trim().isEmpty()) {
                continue;
            }
            
            ProcessedNumber pn = processNumber(numStr.trim());
            if (pn != null) {
                processedNumbers.add(pn);
            }
        }
        
        if (processedNumbers.isEmpty()) {
            return "0";
        }
        
        return calculateFinalResult(processedNumbers);
    }
    
    /**
     * Procesa un número individual
     */
    private static ProcessedNumber processNumber(String number) {
        try {
            String[] parts = number.split("\\.");
            String integerPart = parts[0];
            String decimalPart = (parts.length > 1) ? parts[1] : "";
            
            // Validar que las partes sean numéricas
            validateNumberPart(integerPart);
            if (!decimalPart.isEmpty()) {
                validateNumberPart(decimalPart);
            }
            
            String combined = integerPart + decimalPart;
            BigInteger value;
            
            if (combined.isEmpty() || isAllZeros(combined)) {
                value = BIGINT_ONE;
            } else {
                value = new BigInteger(combined);
            }
            
            return new ProcessedNumber(value, decimalPart.length());
            
        } catch (Exception e) {
            System.err.println("Error procesando número: " + number + " - " + e.getMessage());
            return null;
        }
    }
    
    /**
     * Valida que una parte del número contenga solo dígitos
     */
    private static void validateNumberPart(String part) {
        if (!part.matches("-?\\d+")) {
            throw new IllegalArgumentException("Parte no numérica: " + part);
        }
    }
    
    /**
     * Verifica si un string contiene solo ceros
     */
    private static boolean isAllZeros(String str) {
        return str.matches("0+");
    }
    
    /**
     * Calcula el resultado final
     */
    private static String calculateFinalResult(List<ProcessedNumber> numbers) {
        BigInteger total = BIGINT_ONE;
        int totalDecimals = 0;
        
        for (ProcessedNumber pn : numbers) {
            total = total.multiply(pn.value);
            totalDecimals += pn.decimals;
        }
        
        if (total.equals(BIGINT_ZERO)) {
            return "0";
        }
        
        return formatResult(total.toString(), totalDecimals);
    }
    
    /**
     * Formatea el resultado con punto decimal
     */
    private static String formatResult(String numberStr, int decimalPlaces) {
        int pointPosition = numberStr.length() - decimalPlaces;
        
        if (pointPosition > 0) {
            // Insertar punto en la posición correcta
            String formatted = numberStr.substring(0, pointPosition) + 
                             "." + 
                             numberStr.substring(pointPosition);
            return removeTrailingZeros(formatted);
            
        } else if (pointPosition == 0) {
            // Punto al inicio
            return removeTrailingZeros("0." + numberStr);
            
        } else {
            // Necesita ceros iniciales
            StringBuilder sb = new StringBuilder("0.");
            for (int i = 0; i < -pointPosition; i++) {
                sb.append("0");
            }
            sb.append(numberStr);
            return removeTrailingZeros(sb.toString());
        }
    }
    
    /**
     * Elimina ceros no significativos al final
     */
    private static String removeTrailingZeros(String number) {
        if (!number.contains(".")) {
            return number;
        }
        
        String result = number;
        // Eliminar ceros al final
        while (result.endsWith("0")) {
            result = result.substring(0, result.length() - 1);
        }
        
        // Eliminar punto si queda solo
        if (result.endsWith(".")) {
            result = result.substring(0, result.length() - 1);
        }
        
        return result;
    }
    
    /**
     * Clase interna para números procesados
     */
    private static class ProcessedNumber {
        final BigInteger value;
        final int decimals;
        
        ProcessedNumber(BigInteger value, int decimals) {
            this.value = value;
            this.decimals = decimals;
        }
    }
    
    // ========== MÉTODOS PÚBLICOS ADICIONALES ==========
    
    /**
     * Método para lista de strings
     */
    public static String multiplyDecimalNumbers(List<String> numbersList) {
        if (numbersList == null || numbersList.isEmpty()) {
            return "0";
        }
        return multiplyDecimalNumbers(numbersList.toArray(new String[0]));
    }
    
    /**
     * Método para string separado por comas
     */
    public static String multiplyDecimalNumbers(String numbersString) {
        if (numbersString == null || numbersString.trim().isEmpty()) {
            return "0";
        }
        
        String[] numbers = numbersString.split(",");
        String[] trimmed = new String[numbers.length];
        
        for (int i = 0; i < numbers.length; i++) {
            trimmed[i] = numbers[i].trim();
        }
        
        return multiplyDecimalNumbers(trimmed);
    }
    
    /**
     * Método con logging para debugging
     */
    public static String multiplyWithLog(String[] numbersArray) {
        System.out.println("[OSB] Iniciando multiplicación...");
        System.out.println("[OSB] Input: " + java.util.Arrays.toString(numbersArray));
        
        long startTime = System.currentTimeMillis();
        String result = multiplyDecimalNumbers(numbersArray);
        long endTime = System.currentTimeMillis();
        
        System.out.println("[OSB] Resultado: " + result);
        System.out.println("[OSB] Tiempo ejecución: " + (endTime - startTime) + "ms");
        
        return result;
    }
}