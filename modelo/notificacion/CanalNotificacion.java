package modelo.notificacion;

import modelo.usuario.Usuario;

public interface CanalNotificacion {
    void enviar(String mensaje, Usuario destinatario);
}