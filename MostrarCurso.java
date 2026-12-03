public class MostrarCurso {
     public static void main(String[] args) {
        Curso curso = new Curso();
        curso.nombre = "Programación";

        Estudiante e1 = new Estudiante();
        e1.nombre = "Laura";

        Estudiante e2 = new Estudiante();
        e2.nombre = "Carlos";

        Estudiante e3 = new Estudiante();
        e3.nombre = "Ana";

        curso.estudiantes.add(e1);
        curso.estudiantes.add(e2);
        curso.estudiantes.add(e3);

        for (Estudiante e : curso.estudiantes) {
            System.out.println(e.nombre);
        }
    }
}

