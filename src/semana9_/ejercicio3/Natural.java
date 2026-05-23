package semana9_.ejercicio3;

import java.util.Date;

public class Natural extends Cliente {
    private String apellidos;
    private String nombres;
    private Date fechaNac;
    private String dni;
    private String sexo;

    public Natural() {
    }

    public Natural(String direccion, String telefono, String email, String apellidos, String nombres, Date fechaNac, String dni, String sexo) {
        super(direccion, telefono, email);
        this.apellidos = apellidos;
        this.nombres = nombres;
        this.fechaNac = fechaNac;
        this.dni = dni;
        this.sexo = sexo;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getNombres() {
        return nombres;
    }

    public void setNombres(String nombres) {
        this.nombres = nombres;
    }

    public Date getFechaNac() {
        return fechaNac;
    }

    public void setFechaNac(Date fechaNac) {
        this.fechaNac = fechaNac;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    @Override
    public String toString() {
        return super.toString() + " -> NATURAL{" + "apellidos=" + apellidos + ", nombres=" + nombres + ", dni=" + dni + ", sexo=" + sexo + '}';
    }
}