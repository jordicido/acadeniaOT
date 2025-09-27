import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
        Alumno alumno1 = new Alumno("Jordi", 37, "666445522");
        Alumno alumno2 = new Alumno("Victor", 23, "666445523");
        Profesor profesor1 = new Profesor("Jose", "75486213V","Hacer videos de gallegos");
        Profesor profesor2 = new Profesor("Jordi", "1234567P", "La ESO");
        Curso introGit = new Curso("Introducción a Git", 30, "Básico", profesor2);

        introGit.matricularAlumno(alumno1);
        introGit.matricularAlumno(alumno2);

        ArrayList<Alumno> listaMatriculadosGit = introGit.listarMatriculados();

        System.out.println("Los matriculados en el curso " + introGit.getNombre() + " son: ");
        for (Alumno matriculado: listaMatriculadosGit) {
            System.out.println(matriculado.getNombre() + " con telefono " + matriculado.getTelefono());
        }
    }
}
