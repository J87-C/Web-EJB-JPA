package com.miempresa.controller;

import com.miempresa.dao.CursoDaoLocal;
import com.miempresa.model.Curso;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/CursoServlet")
public class CursoServlet extends HttpServlet {

    @EJB
    private CursoDaoLocal cursoDao;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        List<Curso> allCursos = cursoDao.getAllCursos();
        req.setAttribute("allCursos", allCursos);
        req.getRequestDispatcher("cursinfo.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        int codigoCurso = 0;
        String codigoParam = req.getParameter("codigoCurso");
        if (codigoParam != null && !codigoParam.isEmpty()) {
            codigoCurso = Integer.parseInt(codigoParam);
        }
        String nombreCurso = req.getParameter("nombreCurso");
        int creditos = 0;
        String creditosParam = req.getParameter("creditos");
        if (creditosParam != null && !creditosParam.isEmpty()) {
            creditos = Integer.parseInt(creditosParam);
        }
        int semestre = 0;
        String semestreParam = req.getParameter("semestre");
        if (semestreParam != null && !semestreParam.isEmpty()) {
            semestre = Integer.parseInt(semestreParam);
        }
        int estudiantesAdmitidos = 0;
        String admitidosParam = req.getParameter("estudiantesAdmitidos");
        if (admitidosParam != null && !admitidosParam.isEmpty()) {
            estudiantesAdmitidos = Integer.parseInt(admitidosParam);
        }

        if ("Add".equals(action)) {
            Curso curso = new Curso(nombreCurso, creditos, semestre, estudiantesAdmitidos);
            cursoDao.addCurso(curso);
        } else if ("Edit".equals(action)) {
            Curso curso = cursoDao.getCurso(codigoCurso);
            curso.setNombreCurso(nombreCurso);
            curso.setCreditos(creditos);
            curso.setSemestre(semestre);
            curso.setEstudiantesAdmitidos(estudiantesAdmitidos);
            cursoDao.editCurso(curso);
        } else if ("Delete".equals(action)) {
            cursoDao.deleteCurso(codigoCurso);
        } else if ("Search".equals(action)) {
            Curso curso = cursoDao.getCurso(codigoCurso);
            req.setAttribute("curso", curso);
        }

        List<Curso> allCursos = cursoDao.getAllCursos();
        req.setAttribute("allCursos", allCursos);
        req.getRequestDispatcher("cursinfo.jsp").forward(req, resp);
    }
}