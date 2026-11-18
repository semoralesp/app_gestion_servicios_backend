package com.electromechanic.service_usuario.service;

public class ValidadorRut {
    public static boolean esValido(String rut) {
        if (rut == null) {
            return false;
        }
        String rutLimpio = rut.replace(".", "")
                             .replace("-", "")
                             .trim()
                             .toUpperCase();

        if (!rutLimpio.matches("\\d{7,8}[0-9K]")) {
            return false;
        }
        String numero = rutLimpio.substring(0, rutLimpio.length() - 1);
        char digitoVerificador = rutLimpio.charAt(rutLimpio.length() - 1);
        int suma = 0;
        int multiplicador = 2;

        for (int i = numero.length() - 1; i >= 0; i--) {
            int digito = Character.getNumericValue(numero.charAt(i));
            suma += digito * multiplicador;
            multiplicador++;
            if (multiplicador > 7) {
                multiplicador = 2;
            }
        }
        int resultado = 11 - (suma % 11);
        char digitoEsperado;

        if (resultado == 11) {
            digitoEsperado = '0';
        } else if (resultado == 10) {
            digitoEsperado = 'K';
        } else {
            digitoEsperado = Character.forDigit(resultado, 10);
        }
        return digitoVerificador == digitoEsperado;
    }
}