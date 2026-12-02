import java.time.LocalDate;

public class Ocupacion {

    private final Alumno alumno;
    private final int numeroSilla;
    private final LocalDate fecha;

    public Ocupacion(Alumno alumno, int numeroSilla, LocalDate fecha) {
        this.alumno = alumno;
        this.numeroSilla = numeroSilla;
        this.fecha = fecha;
    }

    public Alumno getAlumno() {
        return alumno;
    }

    public int getNumeroSilla() {
        return numeroSilla;
    }

    public LocalDate getFecha() {
        return fecha;
    }
}