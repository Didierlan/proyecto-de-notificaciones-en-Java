package modelo.usuario;

public class UsuarioPremium extends Usuario {
    private final int nivel;

    public UsuarioPremium(String nombre, String email, int nivel) {
        super(nombre, email);
        if (nivel < 1 || nivel > 3) {
            throw new IllegalArgumentException("El nivel debe estar entre 1 y 3");
        }
        this.nivel = nivel;
    }

    public int getNivel() {
        return nivel;
    }

    @Override
    public String getTipo() {
        return "Premium";
    }
}