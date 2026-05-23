package semana9_.ejercicio3;

public class Juridico extends Cliente {
    private String ruc;
    private String razonSocial;
    private String fax;
    private String contacto;

    public Juridico() {
    }

    public Juridico(String direccion, String telefono, String email, String ruc, String razonSocial, String fax, String contacto) {
        super(direccion, telefono, email);
        this.ruc = ruc;
        this.razonSocial = razonSocial;
        this.fax = fax;
        this.contacto = contacto;
    }

    public String getRuc() {
        return ruc;
    }

    public void setRuc(String ruc) {
        this.ruc = ruc;
    }

    public String getRazonSocial() {
        return razonSocial;
    }

    public void setRazonSocial(String razonSocial) {
        this.razonSocial = razonSocial;
    }

    public String getFax() {
        return fax;
    }

    public void setFax(String fax) {
        this.fax = fax;
    }

    public String getContacto() {
        return contacto;
    }

    public void setContacto(String contacto) {
        this.contacto = contacto;
    }

    @Override
    public String toString() {
        return super.toString() + " -> JURIDICO{" + "ruc=" + ruc + ", razonSocial=" + razonSocial + ", contacto=" + contacto + '}';
    }
}
