package exp3_s7_andriw_ochoa;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// Clase para representar cada venta de entrada
class Venta {
    String ubicacion;
    double costoBase;
    double descuento;
    double costoFinal;

    // Constructor de la venta
    public Venta(String ubicacion, double costoBase, double descuento) {
        this.ubicacion = ubicacion;
        this.costoBase = costoBase;
        this.descuento = descuento;
        this.costoFinal = costoBase - (costoBase * descuento);
    }
}

public class Exp3_S7_Andriw_Ochoa {

    // Variables estáticas para estadísticas globales
    static List<Venta> ventas = new ArrayList<>();
    static double ingresosTotales = 0;
    static int totalVendidas = 0;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            // Menú principal
            System.out.println("\n--- Teatro Moro ---");
            System.out.println("1. Vender entrada");
            System.out.println("2. Ver resumen de ventas");
            System.out.println("3. Generar boleta");
            System.out.println("4. Ver ingresos totales");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar buffer

            switch (opcion) {
                case 1: // Vender entrada
                    System.out.print("Ubicación (VIP/Platea/Balcon): ");
                    String ubicacion = sc.nextLine();

                    double costoBase = 0;
                    if (ubicacion.equalsIgnoreCase("VIP")) costoBase = 100;
                    else if (ubicacion.equalsIgnoreCase("Platea")) costoBase = 70;
                    else if (ubicacion.equalsIgnoreCase("Balcon")) costoBase = 50;
                    else {
                        System.out.println("Ubicación inválida.");
                        break;
                    }

                    System.out.print("¿Es estudiante? (s/n): ");
                    String est = sc.nextLine();
                    System.out.print("¿Es tercera edad? (s/n): ");
                    String ter = sc.nextLine();

                    double desc = 0;
                    if (est.equalsIgnoreCase("s")) desc = 0.10;
                    else if (ter.equalsIgnoreCase("s")) desc = 0.15;

                    // Crear y guardar la venta
                    Venta v = new Venta(ubicacion, costoBase, desc);
                    ventas.add(v);
                    ingresosTotales += v.costoFinal;
                    totalVendidas++;

                    System.out.println("✅ Entrada registrada correctamente.");
                    break;

                case 2: // Resumen de ventas
                    System.out.println("\n--- Resumen de ventas ---");
                    if (ventas.isEmpty()) {
                        System.out.println("No hay ventas registradas.");
                    } else {
                        for (Venta ve : ventas) {
                            System.out.println("Ubicación: " + ve.ubicacion +
                                               " | Costo final: $" + ve.costoFinal +
                                               " | Descuento: " + (ve.descuento * 100) + "%");
                        }
                    }
                    break;

                case 3: // Generar boleta
                    if (ventas.isEmpty()) {
                        System.out.println("No hay ventas registradas.");
                    } else {
                        Venta ult = ventas.get(ventas.size() - 1); // última venta
                        System.out.println("\n-----------------------------");
                        System.out.println("        Teatro Moro");
                        System.out.println("-----------------------------");
                        System.out.println("Ubicación: " + ult.ubicacion);
                        System.out.println("Costo Base: $" + ult.costoBase);
                        System.out.println("Descuento Aplicado: " + (ult.descuento * 100) + "%");
                        System.out.println("Costo Final: $" + ult.costoFinal);
                        System.out.println("-----------------------------");
                        System.out.println("Gracias por su visita al Teatro Moro");
                        System.out.println("-----------------------------");
                    }
                    break;

                case 4: // Ingresos totales
                    System.out.println("\n--- Ingresos Totales ---");
                    System.out.println("Entradas vendidas: " + totalVendidas);
                    System.out.println("Monto acumulado: $" + ingresosTotales);
                    break;

                case 5: // Salida
                    System.out.println("Gracias por su compra");
                    break;

                default:
                    System.out.println("Opción inválida.");
            }
        } while (opcion != 5);

        sc.close();
    }
}
