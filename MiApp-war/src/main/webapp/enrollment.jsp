<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>Enrollment</title>
</head>
<body>
<h1>Inscribir Estudiante en Curso</h1>

<c:if test="${not empty mensaje}">
    <p style="color:green">${mensaje}</p>
</c:if>

<form method="post" action="./EnrollmentServlet">
    <table>
        <tr>
            <td>Estudiante</td>
            <td>
                <select name="studentId">
                    <c:forEach items="${allStudents}" var="s">
                        <option value="${s.studentId}">${s.firstname} ${s.lastname}</option>
                    </c:forEach>
                </select>
            </td>
        </tr>
        <tr>
            <td>Curso</td>
            <td>
                <select name="codigoCurso">
                    <c:forEach items="${allCursos}" var="c">
                        <option value="${c.codigoCurso}">${c.nombreCurso}</option>
                    </c:forEach>
                </select>
            </td>
        </tr>
        <tr>
            <td colspan="2">
                <input type="submit" value="Inscribir">
            </td>
        </tr>
    </table>
</form>

<br>
<h2>Estudiantes y sus Cursos</h2>
<table border="1">
    <tr>
        <th>Estudiante</th>
        <th>Cursos Inscritos</th>
    </tr>
    <c:forEach items="${allStudents}" var="s">
        <tr>
            <td>${s.firstname} ${s.lastname}</td>
            <td>
                <c:forEach items="${s.cursos}" var="c" varStatus="loop">
                    ${c.nombreCurso}<c:if test="${!loop.last}">, </c:if>
                </c:forEach>
            </td>
        </tr>
    </c:forEach>
</table>
<br>
<a href="CursoServlet">Volver a Cursos</a>
</body>
</html>