package modelo.notificacion;

import modelo.usuario.Usuario;

public class SMS implements CanalNotificacion {
    private final String operador;

    public SMS(String operador) {
        if (operador == null || operador.isBlank()) {
            throw new IllegalArgumentException("El operador no puede estar vacío");
        }
        this.operador = operador;
    }

    @Override
    public void enviar(String mensaje, Usuario destinatario) {
        System.out.println("[SMS] Enviando vía " + operador);
        System.out.println("  Para: " + destinatario.getNombre());
        System.out.println("  Mensaje: " + mensaje);
        System.out.println();
    }
}