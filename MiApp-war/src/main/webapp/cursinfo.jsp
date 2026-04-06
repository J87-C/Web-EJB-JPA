<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Curso Information</title>
</head>
<body>
<h1>Curso Information</h1>
<form method="post" action="CursoServlet">
    <table>
        <tr>
            <td>Codigo Curso</td>
            <td><input type="text" name="codigoCurso" value="${curso.codigoCurso}"/></td>
        </tr>
        <tr>
            <td>Nombre Curso</td>
            <td><input type="text" name="nombreCurso" value="${curso.nombreCurso}"/></td>
        </tr>
        <tr>
            <td>Creditos</td>
            <td><input type="text" name="creditos" value="${curso.creditos}"/></td>
        </tr>
        <tr>
            <td>Semestre</td>
            <td><input type="text" name="semestre" value="${curso.semestre}"/></td>
        </tr>
        <tr>
            <td>Estudiantes Admitidos</td>
            <td><input type="text" name="estudiantesAdmitidos" value="${curso.estudiantesAdmitidos}"/></td>
        </tr>
        <tr>
            <td colspan="2">
                <input type="submit" name="action" value="Add">
                <input type="submit" name="action" value="Edit">
                <input type="submit" name="action" value="Delete">
                <input type="submit" name="action" value="Search">
            </td>
        </tr>
    </table>
</form>
<br>
<table border="1">
    <tr>
        <th>Codigo</th>
        <th>Nombre</th>
        <th>Creditos</th>
        <th>Semestre</th>
        <th>Admitidos</th>
    </tr>
    <c:forEach items="${allCursos}" var="c">
        <tr>
            <td>${c.codigoCurso}</td>
            <td>${c.nombreCurso}</td>
            <td>${c.creditos}</td>
            <td>${c.semestre}</td>
            <td>${c.estudiantesAdmitidos}</td>
        </tr>
    </c:forEach>
</table>
<br>
<a href="EnrollmentServlet">Inscribir Estudiante en Curso</a>
</body>
</html>