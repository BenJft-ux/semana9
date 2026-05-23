package semana9_.ejercicio3;

public class Categoria {
    private String tipo;

    public Categoria() {
    }

    public Categoria(String tipo) {
        this.tipo = tipo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return "CATEGORIA{" + "tipo=" + tipo + '}';
    }
}
