package com.miempresa.model;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.List;

@Entity
@Table
@NamedQueries({@NamedQuery(name="Curso.getAll", query = "SELECT c FROM Curso c")})
public class Curso implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column
    private int codigoCurso;

    @Column
    private String nombreCurso;

    @Column
    private int creditos;

    @Column
    private int semestre;

    @Column
    private int estudiantesAdmitidos;

    @ManyToMany(mappedBy = "cursos")
    private List<Student> estudiantes;

    public Curso() {}

    public Curso(String nombreCurso, int creditos, int semestre, int estudiantesAdmitidos) {
        this.nombreCurso = nombreCurso;
        this.creditos = creditos;
        this.semestre = semestre;
        this.estudiantesAdmitidos = estudiantesAdmitidos;
    }

    public int getCodigoCurso() { return codigoCurso; }
    public void setCodigoCurso(int codigoCurso) { this.codigoCurso = codigoCurso; }

    public String getNombreCurso() { return nombreCurso; }
    public void setNombreCurso(String nombreCurso) { this.nombreCurso = nombreCurso; }

    public int getCreditos() { return creditos; }
    public void setCreditos(int creditos) { this.creditos = creditos; }

    public int getSemestre() { return semestre; }
    public void setSemestre(int semestre) { this.semestre = semestre; }

    public int getEstudiantesAdmitidos() { return estudiantesAdmitidos; }
    public void setEstudiantesAdmitidos(int estudiantesAdmitidos) { this.estudiantesAdmitidos = estudiantesAdmitidos; }

    public List<Student> getEstudiantes() { return estudiantes; }
    public void setEstudiantes(List<Student> estudiantes) { this.estudiantes = estudiantes; }
}