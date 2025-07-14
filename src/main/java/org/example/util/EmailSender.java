package org.example.util;

public class EmailSender implements EmailSenderI {
    @Override
    public void enviarEmail(String origen, String destino, String asunto, String cuerpo) {
        System.out.println("=== EMAIL ENVIADO ===");
        System.out.println("De: " + origen);
        System.out.println("Para: " + destino);
        System.out.println("Asunto: " + asunto);
        System.out.println("Cuerpo: " + cuerpo);
        System.out.println("====================");
    }
}

