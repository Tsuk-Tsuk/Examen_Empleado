import java.util.ArrayList;
import java.util.Comparator;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    private static ArrayList<Empleado> empleados = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            try {
                opcion = sc.nextInt();
                sc.nextLine();
                switch(opcion) {
                    case 1 -> registrarTiempoCompleto();
                    case 2 -> registrarMedioTiempo();
                    case 3 -> mostrarEmpleados();
                    case 4 -> mostrarEstadisticas();
                    case 5 -> System.out.println("Usted esta saliendo del sistema...");
                    default -> System.out.println("Opción no valida");
                }
            } catch (InputMismatchException e) {
                System.out.println("Ingrese una opcion valida");
                sc.nextLine();
                opcion = 0;
            }
        } while(opcion != 5);
    }

    private static void mostrarMenu() {
        System.out.println("\n--- MENU DE EMPLEADOS ---");
        System.out.println("1. Registrar empleado tiempo completo");
        System.out.println("2. Registrar empleado medio tiempo");
        System.out.println("3. Mostrar empleados registrados");
        System.out.println("4. Mostrar Estadisticas");
        System.out.println("5. Salir");
        System.out.print("Ingrese opcion: ");
    }

    private static void registrarTiempoCompleto() {
        try {
            System.out.print("Codigo: "); int codigo = sc.nextInt(); sc.nextLine();
            System.out.print("Nombre: "); String nombre = sc.nextLine();
            System.out.print("Apellido: "); String apellido = sc.nextLine();
            System.out.print("Cargo: "); String cargo = sc.nextLine();
            System.out.print("Sueldo base: "); double sueldoBase = sc.nextDouble();
            System.out.print("Bono: "); double bono = sc.nextDouble();

            empleados.add(new EmpleadoTiempoCompleto(codigo, nombre, apellido, cargo, sueldoBase, bono));
            System.out.println("Empleado tiempo completo registrado exitosamente.");
        } catch (Exception e) {
            System.out.println( e.getMessage());
        }
    }
    private static void registrarMedioTiempo() {
        try {
            System.out.print("Codigo: "); int codigo = sc.nextInt(); sc.nextLine();
            System.out.print("Nombre: "); String nombre = sc.nextLine();
            System.out.print("Apellido: "); String apellido = sc.nextLine();
            System.out.print("Cargo: "); String cargo = sc.nextLine();
            System.out.print("Horas trabajadas: "); int horas = sc.nextInt();
            System.out.print("Pago por hora: "); double pagoHora = sc.nextDouble();

            empleados.add(new EmpleadoMedioTiempo(codigo, nombre, apellido, cargo, horas, pagoHora));
            System.out.println("Empleado medio tiempo registrado exitosamente");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    private static void MostrarEstadisticas(){
        if (empleados.isEmpty()) {
            System.out.printf("No hay registros de empleados");
            return;
        }
    }
    private static void mostrarEmpleados() {
        if (empleados.isEmpty()) {
            System.out.println("No hay empleados registrados");
            return;
        }
        System.out.println("\n--- LISTA DE EMPLEADOS REGISTRADOS ---");
        empleados.forEach(System.out::println);
    }

    private static void mostrarEstadisticas() {
        if (empleados.isEmpty()) {
            System.out.println("Lista vacia");
            return;
        }
        Empleado mayor = empleados.stream().max((e1, e2) -> Double.compare(e1.calcularSueldo(), e2.calcularSueldo())).get();
        double promedio = empleados.stream().mapToDouble(Empleado::calcularSueldo).average().orElse(0);

        System.out.println("El empleado con mayor sueldo es: " + mayor.getNombre());
        System.out.printf("El promedio salarial entre todos los empleados es: $%.2f%n", promedio);
    }
}
