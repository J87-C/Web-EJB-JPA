package com.miempresa.controller;

import com.miempresa.dao.CursoDaoLocal;
import com.miempresa.dao.StudentDaoLocal;
import com.miempresa.model.Curso;
import com.miempresa.model.Student;
import jakarta.ejb.EJB;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

@WebServlet("/EnrollmentServlet")
public class EnrollmentServlet extends HttpServlet {

    @EJB
    private StudentDaoLocal studentDao;

    @EJB
    private CursoDaoLocal cursoDao;

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        List<Student> allStudents = studentDao.getAllStudents();
        List<Curso> allCursos = cursoDao.getAllCursos();
        req.setAttribute("allStudents", allStudents);
        req.setAttribute("allCursos", allCursos);
        req.getRequestDispatcher("enrollment.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        int studentId = Integer.parseInt(req.getParameter("studentId"));
        int codigoCurso = Integer.parseInt(req.getParameter("codigoCurso"));

        Student student = studentDao.getStudent(studentId);
        Curso curso = cursoDao.getCurso(codigoCurso);

        if (student != null && curso != null) {
            List<Curso> cursos = student.getCursos();
            if (!cursos.contains(curso)) {
                cursos.add(curso);
                student.setCursos(cursos);
                studentDao.ediStudent(student);
            }
        }

        List<Student> allStudents = studentDao.getAllStudents();
        List<Curso> allCursos = cursoDao.getAllCursos();
        req.setAttribute("allStudents", allStudents);
        req.setAttribute("allCursos", allCursos);
        req.setAttribute("mensaje", "Estudiante inscrito correctamente");
        req.getRequestDispatcher("enrollment.jsp").forward(req, resp);
    }
}