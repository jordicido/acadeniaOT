import java.util.ArrayList;

public class Curso {
    private String nombre;
    private int duracion;
    private String nivel;
    private ArrayList<Alumno> matriculados;
    private Profesor profesor;

    public Curso(String nombre, int duracion, String nivel, Profesor profesor) {
        this.nombre = nombre;
        this.duracion = duracion;
        this.nivel = nivel;
        this.matriculados = new ArrayList<Alumno>();
        this.profesor = profesor;
    }

    public String getNombre() {
        return nombre;
    }

    public ArrayList<Alumno> listarMatriculados() {
        return matriculados;
    }

    public void matricularAlumno(Alumno e) {
        matriculados.add(e);
    }
}
