package semana9_.ejercicio3;

import java.util.Date;
import java.util.List;

public class Personal {
    private String apellido;
    private String nombre;
    private String dni;
    private Date fechaNacimiento;
    private Puesto puesto;
    private Personal jefe;
    private List<Personal> empleadosACargo;

    public Personal() {
    }

    public Personal(String apellido, String nombre, String dni, Date fechaNacimiento, Puesto puesto, Personal jefe, List<Personal> empleadosACargo) {
        this.apellido = apellido;
        this.nombre = nombre;
        this.dni = dni;
        this.fechaNacimiento = fechaNacimiento;
        this.puesto = puesto;
        this.jefe = jefe;
        this.empleadosACargo = empleadosACargo;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public Date getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(Date fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    public Puesto getPuesto() {
        return puesto;
    }

    public void setPuesto(Puesto puesto) {
        this.puesto = puesto;
    }

    public Personal getJefe() {
        return jefe;
    }

    public void setJefe(Personal jefe) {
        this.jefe = jefe;
    }

    public List<Personal> getEmpleadosACargo() {
        return empleadosACargo;
    }

    public void setEmpleadosACargo(List<Personal> empleadosACargo) {
        this.empleadosACargo = empleadosACargo;
    }

    @Override
    public String toString() {
        return "PERSONAL{" + "apellido=" + apellido + ", nombre=" + nombre + ", dni=" + dni + ", fechaNacimiento=" + fechaNacimiento + ", puesto=" + puesto + '}';
    }
}
