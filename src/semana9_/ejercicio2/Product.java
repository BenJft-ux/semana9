package semana9_.ejercicio2;

import semana9_.ejercicio3.Categoria;

public class Producto {
    private int idproducto;
    private String nombre;
    private Double cantidadFbricada;
    private Double costoFabricacion;

    public Producto() {
    }

    public Producto(int idproducto, String nombre, Double cantidadFbricada, Double costoFabricacion) {
        this.idproducto = idproducto;
        this.nombre = nombre;
        this.cantidadFbricada = cantidadFbricada;
        this.costoFabricacion = costoFabricacion;
    }

    public Producto(double d, String disponible, Categoria cat) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public Double getCostoFabricacion() {
        return costoFabricacion;
    }

    public void setCostoFabricacion(Double costoFabricacion) {
        this.costoFabricacion = costoFabricacion;
    }

    public int getIdproducto() {
        return idproducto;
    }

    public void setIdproducto(int idproducto) {
        this.idproducto = idproducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Double getCantidadFbricada() {
        return cantidadFbricada;
    }

    public void setCantidadFbricada(Double cantidadFbricada) {
        this.cantidadFbricada = cantidadFbricada;
    }

    @Override
    public String toString() {
        return "Producto{" + "idproducto=" + idproducto + ", nombre=" + nombre + ", cantidadFbricada=" + cantidadFbricada + ", costoFabricacion=" + costoFabricacion + '}';
    }    
    
}
