package ar.edu.tup.tp6.universidad;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.HashMap;

public class Universidad {
    private String nombre;
    private List<Profesor> profesores = new ArrayList<>();
    private List<Curso> cursos = new ArrayList<>();

    public Universidad(String nombre) {
        this.nombre = nombre;
    }

    public void agregarProfesor(Profesor p) { if (p != null) profesores.add(p); }
    public void agregarCurso(Curso c) { if (c != null) cursos.add(c); }

    public Profesor buscarProfesorPorId(String id) {
        for (Profesor p : profesores) if (p.getId().equalsIgnoreCase(id)) return p;
        return null;
    }
    public Curso buscarCursoPorCodigo(String codigo) {
        for (Curso c : cursos) if (c.getCodigo().equalsIgnoreCase(codigo)) return c;
        return null;
    }

    public void listarProfesores() {
        for (Profesor p : profesores) p.mostrarInfo();
    }
    public void listarCursos() {
        for (Curso c : cursos) c.mostrarInfo();
    }

    public boolean asignarProfesorACurso(String codigoCurso, String idProfesor) {
        Curso c = buscarCursoPorCodigo(codigoCurso);
        Profesor p = buscarProfesorPorId(idProfesor);
        if (c == null || p == null) return false;
        c.setProfesor(p);
        return true;
    }

    public boolean eliminarCurso(String codigo) {
        Curso c = buscarCursoPorCodigo(codigo);
        if (c == null) return false;
        c.setProfesor(null);
        return cursos.remove(c);
    }

    public boolean eliminarProfesor(String id) {
        Profesor p = buscarProfesorPorId(id);
        if (p == null) return false;
        ArrayList<Curso> copia = new ArrayList<>(p.getCursos());
        for (Curso c : copia) {
            c.setProfesor(null);
        }
        return profesores.remove(p);
    }

    public void reporteCantidadCursosPorProfesor() {
        System.out.println("Reporte: cantidad de cursos por profesor");
        Map<String, Integer> conteo = new HashMap<>();
        for (Profesor p : profesores) {
            conteo.put(p.getNombre(), p.getCursos().size());
        }
        for (Map.Entry<String, Integer> e : conteo.entrySet()) {
            System.out.println(" - " + e.getKey() + ": " + e.getValue());
        }
    }
}
