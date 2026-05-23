package semana9_;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import semana9_.ejercicio2.DetalleDeProducto;
import semana9_.ejercicio2.MateriaPrima;
import semana9_.ejercicio3.Categoria;
import semana9_.ejercicio3.Natural;
import semana9_.ejercicio3.Pedido;
import semana9_.ejercicio3.PedidoDetalle;
import semana9_.ejercicio3.Personal;
import semana9_.ejercicio3.Producto;
import semana9_.ejercicio3.Puesto;
import semna9.ejercicio1.Cliente;
import semna9.ejercicio1.Prestamo;

public class Semana9_ {

    public static void main(String[] args) {
        Ejercicio3();
    }
    
    static void Ejercicio1(){
            Cliente c = new Cliente();
            c.setIdcliente(1);
            c.setNombres("Jorge");
            c.setApellidos("Perez");
            c.setDireccion("Av. Lima 123");
            c.setTelefono("987654321");
            
            Prestamo p = new Prestamo();
            p.setIdprestamo(1);
            p.setImporte(1500.75);
            p.setFecha(LocalDate.of(2026, 5, 21));
            p.setCliente(c);
            
            Prestamo p1 = new Prestamo(1, 1500.43, LocalDate.of(2026, 5, 10), c);
            Prestamo p2 = new Prestamo(2, 1700.89, LocalDate.of(2026, 5, 21), c);
            Prestamo p3 = new Prestamo(3, 2445.64, LocalDate.of(2026, 6, 6), c);
            
            List<Prestamo> lista = new ArrayList<>();
            lista.add(p1);
            lista.add(p2);
            lista.add(p3);
            
            for (int i = 0; i < lista.size(); i++) {
                System.out.println(lista.get(i).toString());
                
                if (lista.get(i).getCliente().getIdcliente() == 1){
                    
                }
            
        }
    }
    
    static void Ejercicio2(){
        Producto p1 = new Producto(1, "Producto A",50.00,250.00);
        Producto p2 = new Producto(2, "Producto B",85.15,160.44);
        Producto p3 = new Producto(3, "Producto C",115.78,289.13);
        
        MateriaPrima m1 = new MateriaPrima(1, "Materia A");
        MateriaPrima m2 = new MateriaPrima(2, "Materia B");
        
        DetalleDeProducto dp1 = new DetalleDeProducto(5.45, p1, m1);
        DetalleDeProducto dp2 = new DetalleDeProducto(3.12, p1, m2);
        DetalleDeProducto dp3 = new DetalleDeProducto(1.00, p2, m1);
        DetalleDeProducto dp4 = new DetalleDeProducto(7.11, p3, m2);
        
        List<DetalleDeProducto> lista = new ArrayList<>();
        lista.add(dp1);
        lista.add(dp2);
        lista.add(dp3);
        lista.add(dp4);
        
        for (int i = 0; i < lista.size(); i++) {
            if(lista.get(i).getProducto().getIdproducto() == 2){
                System.out.println(lista.get(i).toString());
            }
        }
    }
    
    static void Ejercicio3(){
            // 1. Crear Categoria y Producto
        Categoria cat = new Categoria("Bebidas");
        Producto prod = new Producto(15.50, "Disponible", cat);

            // 2. Crear Puesto y Personal (con relación de jerarquía)
        Puesto puestoGerente = new Puesto("Gerente", 5000.0);
        Personal jefe = new Personal("Perez", "Juan", "12345678", new Date(), puestoGerente, null, new ArrayList<>());

        Puesto puestoMesero = new Puesto("Mesero", 1500.0);
        Personal empleado = new Personal("Gomez", "Ana", "87654321", new Date(), puestoMesero, jefe, null);

            // 3. Crear Cliente (usamos Natural)
        Natural cliente = new Natural("Av. Lima 123", "999888777", "cliente@mail.com", "Lopez", "Luis", new Date(), "11223344", "Masculino");

            // 4. Crear Detalle de Pedido
        List<PedidoDetalle> detalles = new ArrayList<>();
        detalles.add(new PedidoDetalle(15.50, 2, prod));

            // 5. Crear el Pedido final
        Pedido miPedido = new Pedido(new Date(), true, cliente, empleado, detalles);

            // --- MOSTRAR RESULTADOS ---
        System.out.println("Detalle del Pedido: " + miPedido.toString());
        System.out.println("Personal encargado: " + miPedido.getPersonal().getNombre() + " " + miPedido.getPersonal().getApellido());
        System.out.println("Jefe del personal: " + miPedido.getPersonal().getJefe().getNombre());    
    }
}
