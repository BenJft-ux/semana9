package semana9_.ejercicio3;

import java.util.Date;
import java.util.List;

public class Pedido {
    private Date fecha;
    private boolean estado;
    private Cliente cliente;
    private Personal personal;
    private List<PedidoDetalle> detalles;

    public Pedido() {
    }

    public Pedido(Date fecha, boolean estado, Cliente cliente, Personal personal, List<PedidoDetalle> detalles) {
        this.fecha = fecha;
        this.estado = estado;
        this.cliente = cliente;
        this.personal = personal;
        this.detalles = detalles;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Personal getPersonal() {
        return personal;
    }

    public void setPersonal(Personal personal) {
        this.personal = personal;
    }

    public List<PedidoDetalle> getDetalles() {
        return detalles;
    }

    public void setDetalles(List<PedidoDetalle> detalles) {
        this.detalles = detalles;
    }

    @Override
    public String toString() {
        return "PEDIDO{" + "fecha=" + fecha + ", estado=" + estado + ", cliente=" + cliente + ", personal=" + personal + ", detalles=" + detalles + '}';
    }
}
