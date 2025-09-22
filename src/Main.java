import PatronAdapter.InterfazUsuario;
import PatronBridge.*;
import PatronComposite.ElementoMenu;
import PatronComposite.Menu;
import PatronComposite.Plato;
import PatronDecorator.*;
import PatronFacade.Carrito;
import PatronFacade.Envio;
import PatronFacade.Pago;
import PatronFacade.TiendaFacade;
import PatronFlyweight.*;
import PatronProxy.Archivo;
import PatronProxy.ArchivoProxy;
import PatronProxy.ArchivoReal;
import PatronProxy.Usuario;

public class Main {
    public static void main(String[] args) throws IllegalAccessException {
        System.out.println("==============================================================================");
        System.out.println("Ejercicio 1, patrón adapter.\n");
        InterfazUsuario interfazUsuario = new InterfazUsuario();
        interfazUsuario.imprimir("PDF", "TP Desarrollo de Software 2025");
        interfazUsuario.imprimir("Texto plano" , "TP Desarrollo de Software 2025");
        //interfazUsuario.Imprimir("Texto plano" , "TP Desarrollo de Software 2025 v2");//caso de falla.

        System.out.println("\n==============================================================================");
        System.out.println("Ejercicio 2, patrón bridge.\n");

        TipoNotif alertaSMS = new Alerta(new SMS());
        TipoNotif recordProm = new Recordatorio(new SMS());
        TipoNotif promocionMail = new Promocion(new Email());

        alertaSMS.notificar();
        recordProm.notificar();
        promocionMail.notificar();

        System.out.println("\n==============================================================================");
        System.out.println("Ejercicio 3, patrón decorator.\n");

        Suscripcion suscripcion = new SuscripBase();
        suscripcion = new PackDescargasOffline(suscripcion);
        suscripcion = new PackHD(suscripcion);
        suscripcion = new PackUltraHD(suscripcion);
        System.out.println(suscripcion.descripcion());
        System.out.println("El costo de dicho plan es de: " + suscripcion.costo());

        System.out.println("\n==============================================================================");
        System.out.println("Ejercicio 4, patrón facade.\n");

        Carrito carrito = new Carrito();
        Pago pago = new Pago();
        Envio envio = new Envio();
        TiendaFacade compra = new TiendaFacade(carrito, pago, envio);
        compra.realizarCompra("Coca-cola", "Mercado Pago", "2 de Mayo 13402.");

        System.out.println("\n==============================================================================");
        System.out.println("Ejercicio 5, patrón flyweight.\n");

        FabricaDeArboles fabrica = new FabricaDeArboles();
        for (int i = 0; i < 20 ; i++){
            int x = (int) (Math.random() * 1000); //Genera un número al azar para poder dibujar el árbol.
            int y = (int) (Math.random() * 1000);//Idem x.

            if (!fabrica.agregarPosicionUnica(x, y)){//Si la posición ya existe, se genera una nueva.
                continue;
            }
            String tipo;
            if(i %3  == 0){
                tipo = "Pino";
            } else if (i %3  == 1) {
                tipo = "Abedul";
            } else {
                tipo = "Cedro";
            }
            Arbol arbol = fabrica.obtenerArbol(tipo);
            arbol.dibuijar(x, y);
        }

        System.out.println("\n==============================================================================");
        System.out.println("Ejercicio 6, patrón Proxy.\n");


        Usuario admin = new Usuario("Admin", true);
        Usuario empleado = new Usuario("Empleado", false);
        ArchivoReal archivoReal = new ArchivoReal("TP Patrones Estructurales.");
        Archivo archivo = new ArchivoProxy(archivoReal, admin);
        Archivo archivo1 = new ArchivoProxy(archivoReal, empleado);
        archivo.mostrar();
        //archivo1.mostrar();//linea que genera una excepción debido al false de permiso

        System.out.println("\n==============================================================================");
        System.out.println("Ejercicio 7, patrón Composite.\n");

        // Platos individuales
        ElementoMenu plato1 = new Plato("Milanesa con papas");
        ElementoMenu plato2 = new Plato("Ensalada César");
        ElementoMenu plato3 = new Plato("Sopa del día");

        // Submenú
        Menu menuVegano = new Menu("Menú Vegano");
        menuVegano.agregarElemento(new Plato("Hamburguesa de lentejas"));
        menuVegano.agregarElemento(new Plato("frutas"));

        // Menú principal
        Menu menuPrincipal = new Menu("Menú Principal");
        menuPrincipal.agregarElemento(plato1);
        menuPrincipal.agregarElemento(plato2);
        menuPrincipal.agregarElemento(plato3);
        menuPrincipal.agregarElemento(menuVegano); // Agregamos el submenú

        // Mostrar todos los elementos
        menuPrincipal.mostrar();
    }
}