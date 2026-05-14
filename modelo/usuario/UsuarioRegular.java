package modelo.usuario;

public class UsuarioRegular extends Usuario {

    public UsuarioRegular(String nombre, String email) {
        super(nombre, email);
    }

    @Override
    public String getTipo() {
        return "Regular";
    }
}