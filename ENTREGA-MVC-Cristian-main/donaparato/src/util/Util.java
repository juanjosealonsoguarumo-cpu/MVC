package util;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class Util {

    private Util() {}

    public static boolean esTextoVacio(String texto) {
        return texto == null || texto.trim().isEmpty();
    }

    public static boolean esEnteroPositivo(String texto) {
        if (esTextoVacio(texto)) return false;
        try { 
            return Integer.parseInt(texto.trim()) > 0; 
        } catch (NumberFormatException e) { 
            return false; 
        }
    }

    public static boolean esDecimalPositivo(String texto) {
        if (esTextoVacio(texto)) return false;
        try { 
            return Double.parseDouble(texto.trim().replace(",", ".")) > 0; 
        } catch (NumberFormatException e) { 
            return false; 
        }
    }

    public static int parsearEntero(String texto) {
        try { 
            return Integer.parseInt(texto.trim()); 
        } catch (NumberFormatException e) { 
            return 0; 
        }
    }

    public static double parsearDecimal(String texto) {
        try { 
            return Double.parseDouble(texto.trim().replace(",", ".")); 
        } catch (NumberFormatException e) { 
            return 0.0; 
        }
    }

    public static double porcentajeDescuento(String tipo) {

        if (tipo == null) return 0.0;

        switch (tipo.trim().toUpperCase()) {

            case "A": return 40.0;
            case "B": return 20.0;
            case "C": return 10.0;

            default:  return 0.0;
        }
    }

    public static BigDecimal calcularDescuento(
            BigDecimal subtotal,
            String tipo
    ) {

        double porcentaje =
                porcentajeDescuento(tipo);

        BigDecimal porcentajeBD =
                BigDecimal.valueOf(porcentaje)
                        .divide(
                                BigDecimal.valueOf(100),
                                2,
                                RoundingMode.HALF_UP
                        );

        return subtotal.multiply(porcentajeBD);
    }

    public static String formatearMoneda(
            BigDecimal valor
    ) {

        return String.format(
                "$ %,.2f",
                valor
        );
    }
}