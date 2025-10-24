package ar.edu.tup.tp6.universidad;

public class DemoUniversidad {
    public static void run() {
        System.out.println("\n===== TP6 - Ejercicio 3: Universidad =====");

        Universidad u = new Universidad("UTN");

        Profesor p1 = new Profesor("P1", "Ana Torres", "Programacion");
        Profesor p2 = new Profesor("P2", "Luis Gomez", "Bases de Datos");
        Profesor p3 = new Profesor("P3", "Maria Lopez", "Sistemas Operativos");

        u.agregarProfesor(p1);
        u.agregarProfesor(p2);
        u.agregarProfesor(p3);

        Curso c1 = new Curso("CUR-01", "Programacion I");
        Curso c2 = new Curso("CUR-02", "Programacion II");
        Curso c3 = new Curso("CUR-03", "Bases de Datos");
        Curso c4 = new Curso("CUR-04", "Arquitectura");
        Curso c5 = new Curso("CUR-05", "Sistemas Operativos");

        u.agregarCurso(c1);
        u.agregarCurso(c2);
        u.agregarCurso(c3);
        u.agregarCurso(c4);
        u.agregarCurso(c5);

        // 3) Asignar profesores a cursos
        u.asignarProfesorACurso("CUR-01", "P1");
        u.asignarProfesorACurso("CUR-02", "P1");
        u.asignarProfesorACurso("CUR-03", "P2");
        u.asignarProfesorACurso("CUR-05", "P3");

        // 4) Listar cursos y profesores
        System.out.println("\n-- Cursos con profesor --");
        u.listarCursos();
        System.out.println("\n-- Profesores --");
        u.listarProfesores();
        p1.listarCursos();
        p2.listarCursos();
        p3.listarCursos();

        // 5) Cambiar profesor de un curso
        System.out.println("\n-- Cambiar profesor de CUR-02 a P2 --");
        u.asignarProfesorACurso("CUR-02", "P2");
        u.listarCursos();
        p1.listarCursos();
        p2.listarCursos();

        // 6) Remover un curso
        System.out.println("\n-- Eliminar curso CUR-04 --");
        u.eliminarCurso("CUR-04");
        u.listarCursos();

        // 7) Remover un profesor y dejar cursos sin profesor
        System.out.println("\n-- Eliminar profesor P2 --");
        u.eliminarProfesor("P2");
        u.listarCursos();
        u.listarProfesores();

        // 8) Reporte
        System.out.println("\n-- Reporte cantidad de cursos por profesor --");
        u.reporteCantidadCursosPorProfesor();
    }
}
