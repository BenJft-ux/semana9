package semana9_.ejercicio3;

public class PedidoDetalle {
    private double importe;
    private int cantidad;
    private Producto producto;

    public PedidoDetalle() {
    }

    public PedidoDetalle(double importe, int cantidad, Producto producto) {
        this.importe = importe;
        this.cantidad = cantidad;
        this.producto = producto;
    }

    public double getImporte() {
        return importe;
    }

    public void setImporte(double importe) {
        this.importe = importe;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    @Override
    public String toString() {
        return "PEDIDODETALLE{" + "importe=" + importe + ", cantidad=" + cantidad + ", producto=" + producto + '}';
    }
}
