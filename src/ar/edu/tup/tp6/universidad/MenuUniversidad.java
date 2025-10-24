package ar.edu.tup.tp6.universidad;

import ar.edu.tup.tp6.util.Input;

public class MenuUniversidad {
    private final Universidad uni = new Universidad("UTN");

    private void seed(){
        Profesor p1 = new Profesor("P1", "Ana Torres", "Programacion");
        Profesor p2 = new Profesor("P2", "Luis Gomez", "Bases de Datos");
        Profesor p3 = new Profesor("P3", "Maria Lopez", "Sistemas Operativos");

        uni.agregarProfesor(p1);
        uni.agregarProfesor(p2);
        uni.agregarProfesor(p3);

        Curso c1 = new Curso("CUR-01", "Programacion I");
        Curso c2 = new Curso("CUR-02", "Programacion II");
        Curso c3 = new Curso("CUR-03", "Bases de Datos");
        Curso c4 = new Curso("CUR-04", "Arquitectura");
        Curso c5 = new Curso("CUR-05", "Sistemas Operativos");

        uni.agregarCurso(c1);
        uni.agregarCurso(c2);
        uni.agregarCurso(c3);
        uni.agregarCurso(c4);
        uni.agregarCurso(c5);

        uni.asignarProfesorACurso("CUR-01", "P1");
        uni.asignarProfesorACurso("CUR-02", "P1");
        uni.asignarProfesorACurso("CUR-03", "P2");
        uni.asignarProfesorACurso("CUR-05", "P3");
    }

    private void altaProfesor(){
        String id = Input.leerLinea("ID profesor: ");
        String nombre = Input.leerLinea("Nombre: ");
        String esp = Input.leerLinea("Especialidad: ");
        uni.agregarProfesor(new Profesor(id, nombre, esp));
        System.out.println("Profesor agregado.");
    }

    private void altaCurso(){
        String cod = Input.leerLinea("Codigo curso: ");
        String nom = Input.leerLinea("Nombre: ");
        uni.agregarCurso(new Curso(cod, nom));
        System.out.println("Curso agregado.");
    }

    private void asignarProfesor(){
        String cod = Input.leerLinea("Codigo curso: ");
        String id = Input.leerLinea("ID profesor: ");
        System.out.println(uni.asignarProfesorACurso(cod, id) ? "Asignado." : "Curso o profesor inexistente.");
    }

    private void listarCursos(){ uni.listarCursos(); }
    private void listarProfesores(){ uni.listarProfesores(); }

    private void eliminarCurso(){
        String cod = Input.leerLinea("Codigo curso a eliminar: ");
        System.out.println(uni.eliminarCurso(cod) ? "Eliminado." : "No encontrado.");
    }

    private void eliminarProfesor(){
        String id = Input.leerLinea("ID profesor a eliminar: ");
        System.out.println(uni.eliminarProfesor(id) ? "Eliminado." : "No encontrado.");
    }

    private void reporte(){
        uni.reporteCantidadCursosPorProfesor();
    }

    public void run(){
        seed();
        while(true){
            System.out.println("\n=== MENU UNIVERSIDAD ===");
            System.out.println("1) Alta profesor");
            System.out.println("2) Alta curso");
            System.out.println("3) Asignar profesor a curso");
            System.out.println("4) Listar cursos");
            System.out.println("5) Listar profesores");
            System.out.println("6) Eliminar curso");
            System.out.println("7) Eliminar profesor");
            System.out.println("8) Reporte cursos por profesor");
            System.out.println("0) Volver");
            int op = Input.leerInt("> ");
            switch(op){
                case 1: altaProfesor(); break;
                case 2: altaCurso(); break;
                case 3: asignarProfesor(); break;
                case 4: listarCursos(); break;
                case 5: listarProfesores(); break;
                case 6: eliminarCurso(); break;
                case 7: eliminarProfesor(); break;
                case 8: reporte(); break;
                case 0: return;
                default: System.out.println("Opcion invalida.");
            }
        }
    }
}
