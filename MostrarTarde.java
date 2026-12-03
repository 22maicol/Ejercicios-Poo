import java.util.ArrayList;

public class MostrarTarde {
    public static void main(String[] args) {
        ArrayList<Estudiante> estudiantes= new ArrayList<>();

        Estudiante e1 = new Estudiante();
        e1.nombre = "Laura";
        e1.jornada = Jornada.MAÑANA;

        Estudiante e2 = new Estudiante();
        e2.nombre = "Carlos";
        e2.jornada = Jornada.TARDE;

        Estudiante e3 = new Estudiante();
        e3.nombre = "Ana";
        e3.jornada = Jornada.TARDE;

        estudiantes.add(e1);
        estudiantes.add(e2);
        estudiantes.add(e3);

        for (Estudiante e : estudiantes) {
            if (e.jornada == Jornada.TARDE) {
                System.out.println(e.nombre);
            }
        }
    }
}

