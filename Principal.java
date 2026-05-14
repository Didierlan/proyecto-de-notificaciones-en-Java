import modelo.usuario.*;
import modelo.notificacion.*;
import java.util.List;

public class Principal {
    public static void main(String[] args) {
        Usuario usuario1 = new UsuarioPremium("Ana López", "ana@correo.com", 2);
        Usuario usuario2 = new UsuarioRegular("Carlos Pérez", "carlos@correo.com");

        CanalNotificacion email = new Email("smtp.gmail.com");
        CanalNotificacion sms = new SMS("Movistar");
        CanalNotificacion push = new Push("MiApp");

        List<CanalNotificacion> canales = List.of(email, sms, push);

        String mensaje = "¡Tu pedido ha sido enviado!";

        System.out.println("=== Enviando mensaje a usuario premium ===");
        for (CanalNotificacion canal : canales) {
            canal.enviar(mensaje, usuario1);
        }

        System.out.println("=== Enviando mensaje a usuario regular ===");
        for (CanalNotificacion canal : canales) {
            canal.enviar(mensaje, usuario2);
        }
    }
}