package com.miempresa.dao;

import com.miempresa.model.Curso;
import jakarta.ejb.Local;
import java.util.List;

@Local
public interface CursoDaoLocal {

    void addCurso(Curso curso);

    void editCurso(Curso curso);

    void deleteCurso(int codigoCurso);

    Curso getCurso(int codigoCurso);

    List<Curso> getAllCursos();
}