package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EmailTest {
    @Test
    void correoNulo() {
        Email val = new Email();
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> val.isValidEmail(null)
        );
        assertEquals("El correo no puede ser nulo o vacío", ex.getMessage());
    }

    @Test
    void correoVacio() {
        Email val = new Email();
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> val.isValidEmail("")
        );
        assertEquals("El correo no puede ser nulo o vacío", ex.getMessage());
    }

    @Test
    void sinArroba() {
        Email val = new Email();
        assertFalse(val.isValidEmail("usuario.gmail.com"));
    }

    @Test
    void dominioInvalido() {
        Email val = new Email();
        assertFalse(val.isValidEmail("usuario@com"));
    }

    @Test
    void formatoCorrecto() {
        Email val = new Email();
        assertTrue(val.isValidEmail("cliente123@tienda.com"));
    }

    @Test
    void localTerminaEnPunto() {
        Email val = new Email();
        assertFalse(val.isValidEmail("cliente.@gmail.com"));
    }

    @Test
    void dosPuntosConsecutivos() {
        Email val = new Email();
        assertFalse(val.isValidEmail("cli..ente@gmail.com"));
    }

    @Test
    void dominioMuyCorto() {
        Email val = new Email();
        assertFalse(val.isValidEmail("cliente@t.com"));
    }

    @Test
    void extensionInvalida() {
        Email val = new Email();
        assertFalse(val.isValidEmail("cliente@tienda.xyz"));
    }

    @Test
    void correoMinimoPermitido() {
        Email val = new Email();
        assertTrue(val.isValidEmail("a@b.co"));
    }
}