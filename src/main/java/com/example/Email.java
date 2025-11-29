package com.example;
public class Email {

    public boolean isValidEmail(String email) {

        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("El correo no puede ser nulo o vacío");
        }

        if (email.length() < 6 || email.length() > 254) {
            return false;
        }

        // Debe contener "@"
        if (!email.contains("@")) {
            return false;
        }

        String[] partes = email.split("@");

        if (partes.length != 2) {
            return false;
        }

        String local = partes[0];
        String dominio = partes[1];

        // Parte local vacía o inválida
        if (local.isEmpty()) return false;
        if (local.startsWith(".") || local.endsWith(".")) return false;
        if (local.contains("..")) return false;

        // Solo letras, números, puntos, guiones, guion bajo
        if (!local.matches("[A-Za-z0-9._-]+")) return false;

        // El dominio debe tener al menos un punto
        if (!dominio.contains(".")) return false;

        String[] partesDominio = dominio.split("\\.");

        if (partesDominio.length < 2) return false;

        String nombreDominio = partesDominio[0];
        String extension = partesDominio[partesDominio.length - 1];

        // Dominio debe tener al menos 2 caracteres
        if (nombreDominio.length() < 2) return false;

        // Extensión permitida mínima: 2 caracteres
        if (extension.length() < 2) return false;

        // Extensiones comunes
        if (!extension.matches("com|net|org|edu|gov|pe|co")) {
            return false;
        }

        return true;
    }
}