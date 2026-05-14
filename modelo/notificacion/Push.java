package modelo.notificacion;

import modelo.usuario.Usuario;

public class Push implements CanalNotificacion {
    private final String appId;

    public Push(String appId) {
        if (appId == null || appId.isBlank()) {
            throw new IllegalArgumentException("El appId no puede estar vacío");
        }
        this.appId = appId;
    }

    @Override
    public void enviar(String mensaje, Usuario destinatario) {
        System.out.println("[PUSH] Enviando desde app: " + appId);
        System.out.println("  Para: " + destinatario.getNombre() + " (" + destinatario.getTipo() + ")");
        System.out.println("  Notificación: " + mensaje);
        System.out.println();
    }
}