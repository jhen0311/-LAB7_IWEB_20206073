<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>


<form action="MascotaServlet" method="post">

    Nombre:
    <input type="text" name="nombre">

    Edad:
    <input type="number" name="edad">

    Peso:
    <input type="number" name="peso">

    <select name="especie">

        <c:forEach items="${especies}" var="e">
            <option value="${e.idespecie}">
                    ${e.nombre}
            </option>
        </c:forEach>

    </select>


    //Veterinario:
    <select name="veterinario">

        <c:forEach items="${veterinarios}" var="v">
            <option value="${v.idveterinario}">
                    ${v.nombre}
            </option>
        </c:forEach>

    </select>


    //Dueno:
    <select name="dueno">

        <c:forEach items="${duenos}" var="d">
            <option value="${d.iddueno}">
                    ${d.nombre}
            </option>
        </c:forEach>

    </select>

    <button type="submit">
        Registrar
    </button>

</form>


//FILTRO POR ESPECIE
<form action="MascotaServlet">

    <select name="filtroEspecie">

        <option value="0">
            Todas
        </option>

        <c:forEach items="${especies}" var="e">

            <option value="${e.idespecie}">
                    ${e.nombre}
            </option>

        </c:forEach>

    </select>

    <button>
        Guardar
    </button>

</form>

//TABLA:
<table>

    <c:forEach items="${lista}" var="m">

        <tr>
            <td>${m.idmascota}
            <td>${m.nombre}</td>
            <td>${m.edad}</td>
            <td>${m.peso}</td>
            <td>${m.especie.nombre}</td>
            <td>${m.veterinario.nombre}</td>
            <td>${m.dueno.nombre}</td>

        </tr>

    </c:forEach>

</table>

</html>
