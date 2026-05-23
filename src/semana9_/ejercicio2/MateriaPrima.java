package semana9_.ejercicio2;

public class MateriaPrima {
    private int idMateriaPrima;
    private String nombre;

    public MateriaPrima() {
    }

    public MateriaPrima(int idMateriaPrima, String nombre) {
        this.idMateriaPrima = idMateriaPrima;
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getIdMateriaPrima() {
        return idMateriaPrima;
    }

    public void setIdMateriaPrima(int idMateriaPrima) {
        this.idMateriaPrima = idMateriaPrima;
    }

    @Override
    public String toString() {
        return "MateriaPrima{" + "idMateriaPrima=" + idMateriaPrima + ", nombre=" + nombre + '}';
    }
            
}
