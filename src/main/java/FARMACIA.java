import java.util.Scanner;


public class FARMACIA {




    static int MAX = 100;




    static String[] codigos = new String[MAX];
    static String[] nombres = new String[MAX];
    static double[] preciosCompra = new double[MAX];
    static double[] preciosVenta = new double[MAX];
    static int[] existencias = new int[MAX];
    static int[] vendidos = new int[MAX];
    static int totalMedicamentos = 0;




    static String[] diasVenta = new String[MAX];
    static double[] totalesVenta = new double[MAX];
    static int totalVentas = 0;


    static String[] usuarios = {"empleado 1", "empleado 2"};
    static String[] contrasenas = {"1234", "5678"};


    static String nombreFarmacia = "Farmacia Rosarito";
    static double ivaPorcentaje = 0.16;
    static double descuentoInapam = 0.10;


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);


        agregarEjemplo("M1", "Paracetamol", 10.0, 20.0, 30);
        agregarEjemplo("M2", "Ibuprofeno", 15.0, 28.0, 20);
        System.out.println("   Bienvenido a " + nombreFarmacia);




        boolean accesoCorrecto = false;
        String empleadoActual = "";


        for (int intento = 1; intento <= 3; intento++) {
            System.out.print("Usuario: ");
            String u = sc.nextLine();
            System.out.print("Contrasena: ");
            String c = sc.nextLine();


            for (int j = 0; j < usuarios.length; j++) {
                if (usuarios[j].equals(u) && contrasenas[j].equals(c)) {
                    accesoCorrecto = true;
                    empleadoActual = u;
                    break;
                }
            }


            if (accesoCorrecto) {
                break;
            } else {
                System.out.println("Datos incorrectos. Intento " + intento + " de 3.");
            }
        }


        if (!accesoCorrecto) {
            System.out.println("Demasiados intentos fallidos. Cerrando sistema...");
            sc.close();
            return;
        }


        System.out.println("Hola " + empleadoActual + ", sesion iniciada.");


        int opcion = 0;
        while (opcion != 6) {
            System.out.println("--- MENU PRINCIPAL ---");
            System.out.println("1. Registrar medicamento");
            System.out.println("2. Buscar medicamento");
            System.out.println("3. Modificar medicamento");
            System.out.println("4. Hacer venta");
            System.out.println("5. Ver reportes");
            System.out.println("6. Cerrar sesion");
            System.out.print("Elige una opcion: ");
            opcion = Integer.parseInt(sc.nextLine());


            if (opcion == 1) {
                registrarMedicamento(sc);
            } else if (opcion == 2) {
                buscarMedicamento(sc);
            } else if (opcion == 3) {
                modificarMedicamento(sc);
            } else if (opcion == 4) {
                hacerVenta(sc);
            } else if (opcion == 5) {
                verReportes();
            } else if (opcion == 6) {
                System.out.print("Seguro que quieres salir? (s/n): ");
                String resp = sc.nextLine();
                if (resp.equalsIgnoreCase("s")) {
                    mostrarResumenCierre();
                } else {
                    opcion = 0;
                }
            } else {
                System.out.println("Opcion no valida, intenta de nuevo.");
            }
        }


        sc.close();
    }


    static void agregarEjemplo(String cod, String nom, double pCompra, double pVenta, int stock) {
        codigos[totalMedicamentos] = cod;
        nombres[totalMedicamentos] = nom;
        preciosCompra[totalMedicamentos] = pCompra;
        preciosVenta[totalMedicamentos] = pVenta;
        existencias[totalMedicamentos] = stock;
        vendidos[totalMedicamentos] = 0;
        totalMedicamentos++;
    }


    static void registrarMedicamento(Scanner sc) {
        if (totalMedicamentos >= MAX) {
            System.out.println("Ya no hay espacio en el inventario.");
            return;
        }


        System.out.println("--- REGISTRAR MEDICAMENTO ---");
        System.out.print("Codigo: ");
        String cod = sc.nextLine();
        System.out.print("Nombre: ");
        String nom = sc.nextLine();
        System.out.print("Precio de compra: ");
        double pCompra = Double.parseDouble(sc.nextLine());
        System.out.print("Precio de venta: ");
        double pVenta = Double.parseDouble(sc.nextLine());
        System.out.print("Existencias: ");
        int stock = Integer.parseInt(sc.nextLine());


        codigos[totalMedicamentos] = cod;
        nombres[totalMedicamentos] = nom;
        preciosCompra[totalMedicamentos] = pCompra;
        preciosVenta[totalMedicamentos] = pVenta;
        existencias[totalMedicamentos] = stock;
        vendidos[totalMedicamentos] = 0;
        totalMedicamentos++;


        System.out.println("Medicamento guardado correctamente.");
    }


    static void buscarMedicamento(Scanner sc) {
        System.out.print("Escribe el nombre o codigo a buscar: ");
        String buscar = sc.nextLine().toLowerCase();
        boolean encontrado = false;


        for (int i = 0; i < totalMedicamentos; i++) {
            if (nombres[i].toLowerCase().contains(buscar) || codigos[i].toLowerCase().contains(buscar)) {
                System.out.println("Codigo: " + codigos[i]
                        + " | Nombre: " + nombres[i]
                        + " | Compra: $" + preciosCompra[i]
                        + " | Venta: $" + preciosVenta[i]
                        + " | Stock: " + existencias[i]);
                encontrado = true;
            }
        }


        if (!encontrado) {
            System.out.println("No se encontro ningun medicamento con ese dato.");
        }
    }


    static void modificarMedicamento(Scanner sc) {
        System.out.print("Codigo del medicamento a modificar: ");
        String cod = sc.nextLine();
        int pos = -1;


        for (int i = 0; i < totalMedicamentos; i++) {
            if (codigos[i].equalsIgnoreCase(cod)) {
                pos = i;
                break;
            }
        }


        if (pos == -1) {
            System.out.println("No existe un medicamento con ese codigo.");
            return;
        }


        System.out.println("Editando: " + nombres[pos]);
        System.out.print("Nuevo nombre: ");
        nombres[pos] = sc.nextLine();
        System.out.print("Nuevo precio de venta: ");
        preciosVenta[pos] = Double.parseDouble(sc.nextLine());
        System.out.print("Nuevas existencias: ");
        existencias[pos] = Integer.parseInt(sc.nextLine());


        System.out.println("Datos actualizados!");
    }


    static void hacerVenta(Scanner sc) {
        if (totalVentas >= MAX) {
            System.out.println("Se alcanzo el limite de ventas registradas.");
            return;
        }


        System.out.print("Dia de la semana: ");
        String dia = sc.nextLine();


        String[] prodTicket = new String[50];
        int[] cantTicket = new int[50];
        double[] impTicket = new double[50];
        int itemsTicket = 0;


        double subtotal = 0;
        int totalPiezas = 0;


        String seguir = "s";
        while (seguir.equalsIgnoreCase("s")) {
            System.out.print("Codigo del medicamento: ");
            String cod = sc.nextLine();
            int pos = -1;


            for (int i = 0; i < totalMedicamentos; i++) {
                if (codigos[i].equalsIgnoreCase(cod)) {
                    pos = i;
                    break;
                }
            }


            if (pos == -1) {
                System.out.println("Codigo no encontrado.");
            } else {
                System.out.print("Cantidad (disponibles: " + existencias[pos] + "): ");
                int cant = Integer.parseInt(sc.nextLine());


                if (cant > 0 && cant <= existencias[pos]) {
                    double importe = cant * preciosVenta[pos];
                    subtotal = subtotal + importe;
                    totalPiezas = totalPiezas + cant;


                    existencias[pos] = existencias[pos] - cant;
                    vendidos[pos] = vendidos[pos] + cant;


                    prodTicket[itemsTicket] = nombres[pos];
                    cantTicket[itemsTicket] = cant;
                    impTicket[itemsTicket] = importe;
                    itemsTicket++;
                } else {
                    System.out.println("Cantidad invalida o sin stock suficiente.");
                }
            }


            System.out.print("Agregar otro producto? (s/n): ");
            seguir = sc.nextLine();
        }


        if (subtotal == 0) {
            System.out.println("Venta cancelada (no se agregaron productos).");
            return;
        }


        System.out.print("Cuenta con credencial INAPAM (10% desc)? (s/n): ");
        String inapam = sc.nextLine();
        double descuento = 0;
        if (inapam.equalsIgnoreCase("s")) {
            descuento = subtotal * descuentoInapam;
        }


        double subtotalConDescuento = subtotal - descuento;
        double iva = subtotalConDescuento * ivaPorcentaje;
        double total = subtotalConDescuento + iva;
        diasVenta[totalVentas] = dia;
        totalesVenta[totalVentas] = total;
        totalVentas++;


        System.out.println("=== TICKET DE COMPRA ===");
        System.out.println(nombreFarmacia + " - Dia: " + dia);
        System.out.println("-----");
        for (int i = 0; i < itemsTicket; i++) {
            System.out.println(prodTicket[i] + " x" + cantTicket[i] + " = $" + impTicket[i]);
        }
        System.out.println("----");
        System.out.println("Total de piezas: " + totalPiezas);
        System.out.println("Subtotal: $" + subtotal);
        System.out.println("Descuento INAPAM: -$" + descuento);
        System.out.println("IVA (16%): $" + iva);
        System.out.println("TOTAL A PAGAR: $" + total);
        System.out.println("====");
    }


    static void verReportes() {
        double sumaTotal = 0;
        for (int i = 0; i < totalVentas; i++) {
            sumaTotal = sumaTotal + totalesVenta[i];
        }


        System.out.println("--- REPORTES GENERALES ---");
        System.out.println("Ventas realizadas: " + totalVentas);
        System.out.println("Ingresos acumulados: $" + sumaTotal);


        System.out.println("Detalle de ventas por dia:");
        if (totalVentas == 0) {
            System.out.println("Aun no hay ventas registradas.");
        } else {
            for (int i = 0; i < totalVentas; i++) {
                System.out.println("- " + diasVenta[i] + ": $" + totalesVenta[i]);
            }
        }


        System.out.println("\nUnidades vendidas por producto:");
        int maxVendidos = 0;
        String masVendido = "Ninguno";


        for (int i = 0; i < totalMedicamentos; i++) {
            System.out.println("- " + nombres[i] + ": " + vendidos[i] + " pzas");
            if (vendidos[i] > maxVendidos) {
                maxVendidos = vendidos[i];
                masVendido = nombres[i];
            }
        }


        System.out.println("Producto mas vendido: " + masVendido + " (" + maxVendidos + " pzas)");
    }


    static void mostrarResumenCierre() {
        double dineroTotal = 0;
        for (int i = 0; i < totalVentas; i++) {
            dineroTotal = dineroTotal + totalesVenta[i];
        }


        System.out.println("\n=== CORTE DE CAJA / CIERRE ===");
        System.out.println("Total de ventas en el turno: " + totalVentas);
        System.out.println("Dinero total generado: $" + dineroTotal);
        System.out.println("Sesion cerrada. Hasta luego!");
    }
}
