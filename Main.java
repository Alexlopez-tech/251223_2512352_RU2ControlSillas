import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class Main {

    static Scanner teclado = new Scanner(System.in);
    static ControlAula control = new ControlAula();

    public static void main(String[] args) {
        mostrarMenu();
    }

    public static void mostrarMenu() {
        int opcion;

        do {
            System.out.println("\n================================");
            System.out.println(" SISTEMA DE CONTROL DE SILLAS");
            System.out.println("================================");
            System.out.println("1. Registrar alumno y ocupacion");
            System.out.println("2. Consultar ocupacion por alumno");
            System.out.println("3. Consultar ocupacion por silla y fecha");
            System.out.println("4. Mostrar todos los registros");
            System.out.println("5. Salir");
            System.out.println("================================");
            System.out.print("Seleccione una opcion: ");

            String entrada = teclado.nextLine();

            try {
                opcion = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Error: debe ingresar un numero.");
                opcion = 0;
                continue;
            }

            switch (opcion) {
                case 1 -> registrar();
                case 2 -> consultarAlumno();
                case 3 -> consultarSilla();
                case 4 -> control.mostrarRegistros();
                case 5 -> System.out.println("Gracias por utilizar el sistema.");
                default -> System.out.println("Opcion no valida.");
            }

        } while (opcion != 5);
    }

    public static void registrar() {
        System.out.println("\n===== REGISTRAR OCUPACION =====");

        System.out.print("Nombre del alumno: ");
        String nombre = teclado.nextLine().trim();

        if (nombre.isEmpty()) {
            System.out.println("Error: el nombre no puede estar vacio.");
            return;
        }

        System.out.print("Matricula del alumno: ");
        String matricula = teclado.nextLine().trim();

        if (matricula.isEmpty()) {
            System.out.println("Error: la matricula no puede estar vacia.");
            return;
        }

        System.out.print("Numero de silla (5 digitos): ");
        String entradaSilla = teclado.nextLine();

        int numeroSilla;

        try {
            numeroSilla = Integer.parseInt(entradaSilla);
        } catch (NumberFormatException e) {
            System.out.println("Error: numero de silla no valido.");
            return;
        }

        System.out.print("Fecha (AAAA-MM-DD): ");
        String entradaFecha = teclado.nextLine();

        LocalDate fecha;

        try {
            fecha = LocalDate.parse(entradaFecha);
        } catch (DateTimeParseException e) {
            System.out.println("Error: formato de fecha incorrecto.");
            return;
        }

        Alumno alumno = new Alumno(nombre, matricula);
        Ocupacion ocupacion = new Ocupacion(alumno, numeroSilla, fecha);

        if (control.registrarOcupacion(ocupacion)) {
            System.out.println("¡Ocupacion registrada correctamente!");
        } else {
            System.out.println("No se pudo registrar la ocupacion.");
            System.out.println("Verifique que la silla tenga 5 digitos,");
            System.out.println("que este disponible y que el alumno");
            System.out.println("no tenga otra silla asignada ese dia.");
        }
    }

    public static void consultarAlumno() {
        System.out.println("\n===== CONSULTAR POR ALUMNO =====");

        System.out.print("Ingrese la matricula: ");
        String matricula = teclado.nextLine().trim();

        List<Ocupacion> encontrados = control.buscarPorAlumno(matricula);

        if (encontrados.isEmpty()) {
            System.out.println("No se encontraron registros.");
        } else {
            for (Ocupacion registro : encontrados) {
                System.out.println("-----------------------------");
                System.out.println("Alumno: " + registro.getAlumno().getNombre());
                System.out.println("Matricula: " + registro.getAlumno().getMatricula());
                System.out.println("Silla: " + registro.getNumeroSilla());
                System.out.println("Fecha: " + registro.getFecha());
            }
        }
    }

    public static void consultarSilla() {
        System.out.println("\n===== CONSULTAR POR SILLA =====");

        System.out.print("Numero de silla: ");
        String entradaSilla = teclado.nextLine();

        int numeroSilla;

        try {
            numeroSilla = Integer.parseInt(entradaSilla);
        } catch (NumberFormatException e) {
            System.out.println("Error: numero de silla no valido.");
            return;
        }

        System.out.print("Fecha (AAAA-MM-DD): ");
        String entradaFecha = teclado.nextLine();

        LocalDate fecha;

        try {
            fecha = LocalDate.parse(entradaFecha);
        } catch (DateTimeParseException e) {
            System.out.println("Error: formato de fecha incorrecto.");
            return;
        }

        Ocupacion resultado = control.buscarPorSilla(numeroSilla, fecha);

        if (resultado == null) {
            System.out.println("No hay ocupacion registrada para esa silla y fecha.");
        } else {
            System.out.println("Alumno: " + resultado.getAlumno().getNombre());
            System.out.println("Matricula: " + resultado.getAlumno().getMatricula());
            System.out.println("Silla: " + resultado.getNumeroSilla());
            System.out.println("Fecha: " + resultado.getFecha());
        }
    }
}