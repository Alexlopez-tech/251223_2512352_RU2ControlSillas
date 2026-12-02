import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ControlAula {

    private final ArrayList<Ocupacion> registros;

    public ControlAula() {
        registros = new ArrayList<>();
    }

    public boolean registrarOcupacion(Ocupacion ocupacion) {
        if (ocupacion == null) {
            return false;
        }

        int silla = ocupacion.getNumeroSilla();
        LocalDate fecha = ocupacion.getFecha();
        String matricula = ocupacion.getAlumno().getMatricula();

        if (silla < 10000 || silla > 99999) {
            return false;
        }

        if (!verificarSillaDisponible(silla, fecha)) {
            return false;
        }

        for (Ocupacion registro : registros) {
            if (registro.getAlumno().getMatricula().equalsIgnoreCase(matricula)
                    && registro.getFecha().equals(fecha)) {
                return false;
            }
        }

        registros.add(ocupacion);
        return true;
    }

    public List<Ocupacion> buscarPorAlumno(String matricula) {
        List<Ocupacion> encontrados = new ArrayList<>();

        for (Ocupacion registro : registros) {
            if (registro.getAlumno().getMatricula().equalsIgnoreCase(matricula)) {
                encontrados.add(registro);
            }
        }

        return encontrados;
    }

    public Ocupacion buscarPorSilla(int numeroSilla, LocalDate fecha) {
        for (Ocupacion registro : registros) {
            if (registro.getNumeroSilla() == numeroSilla
                    && registro.getFecha().equals(fecha)) {
                return registro;
            }
        }

        return null;
    }

    public void mostrarRegistros() {
        if (registros.isEmpty()) {
            System.out.println("No existen registros de ocupacion.");
            return;
        }

        System.out.println("\n===== REGISTROS DE OCUPACION =====");

        for (Ocupacion registro : registros) {
            System.out.println("-----------------------------");
            System.out.println("Alumno: " + registro.getAlumno().getNombre());
            System.out.println("Matricula: " + registro.getAlumno().getMatricula());
            System.out.println("Numero de silla: " + registro.getNumeroSilla());
            System.out.println("Fecha: " + registro.getFecha());
        }

        System.out.println("-----------------------------");
    }

    public boolean verificarSillaDisponible(int numeroSilla, LocalDate fecha) {
        for (Ocupacion registro : registros) {
            if (registro.getNumeroSilla() == numeroSilla
                    && registro.getFecha().equals(fecha)) {
                return false;
            }
        }

        return true;
    }
}