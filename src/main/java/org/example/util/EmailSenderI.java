package org.example.util;

public interface EmailSenderI {

    void enviarEmail(String origen, String destino, String asunto, String cuerpo);
}
