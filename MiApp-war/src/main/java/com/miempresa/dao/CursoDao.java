package com.miempresa.dao;

import com.miempresa.model.Curso;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;

@Stateless
public class CursoDao implements CursoDaoLocal {

    @PersistenceContext
    private EntityManager em;

    @Override
    public void addCurso(Curso curso) {
        em.persist(curso);
    }

    @Override
    public void editCurso(Curso curso) {
        em.merge(curso);
    }

    @Override
    public void deleteCurso(int codigoCurso) {
        em.remove(getCurso(codigoCurso));
    }

    @Override
    public Curso getCurso(int codigoCurso) {
        return em.find(Curso.class, codigoCurso);
    }

    @Override
    public List<Curso> getAllCursos() {
        return em.createNamedQuery("Curso.getAll", Curso.class).getResultList();
    }
}