package modelo.notificacion;

import modelo.usuario.Usuario;

public class Email implements CanalNotificacion {
    private final String servidor;

    public Email(String servidor) {
        if (servidor == null || servidor.isBlank()) {
            throw new IllegalArgumentException("El servidor no puede estar vacío");
        }
        this.servidor = servidor;
    }

    @Override
    public void enviar(String mensaje, Usuario destinatario) {
        System.out.println("[EMAIL] Enviando desde " + servidor);
        System.out.println("  Para: " + destinatario.getEmail());
        System.out.println("  Mensaje: " + mensaje);
        System.out.println();
    }
}