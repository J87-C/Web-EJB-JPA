package com.miempresa.dao;

import com.miempresa.model.Student;
import jakarta.ejb.Local;
import java.util.List;


@Local
public interface StudentDaoLocal {

    void addStudent(Student student);

    void ediStudent(Student student);

    void deleteStudent(int studentId);

    Student getStudent(int studentId);

    List<Student> getAllStudents();

}