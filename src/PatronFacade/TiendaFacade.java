package PatronFacade;

public class TiendaFacade {
    private Carrito carrito;
    private Pago pago;
    private Envio envio;

    public TiendaFacade(Carrito carrito, Pago pago, Envio envio) {
        this.carrito = carrito;
        this.pago = pago;
        this.envio = envio;
    }
    public void realizarCompra(String producto, String medio, String domicilio){
        System.out.println("Agregando producto " + producto);
        carrito.agregar(producto);
        System.out.println("Redirigiendo a pago...");
        pago.pagar(medio);
        System.out.println("Pago realizado correctamente.\n");
        System.out.println("Redirigiendo a sección entrega...");
        envio.enviar(domicilio);
    }
}
