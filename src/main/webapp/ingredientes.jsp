<%@ page contentType="text/html;charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="org.example.model.Ingrediente" %>

<html>
<head>
    <title>Registro de Ingredientes</title>
    <link rel="stylesheet" href="css/ingredientes.css">
</head>
<body>

<header>
    Registro de Ingredientes
</header>

<div class="container">

    <!-- FORMULARIO -->
    <div class="form-card">
        <form action="ingredientes" method="post">
            <input type="number" name="id" placeholder="ID del ingrediente" required>
            <input type="text" name="nombre" placeholder="Nombre del ingrediente" required>
            <input type="number" step="0.01" name="costo" placeholder="Costo" required>
            <input type="text" name="unidad" placeholder="Unidad de medida" required>

            <div class="form-actions">
                <button type="reset" class="btn-cancel">Cancelar</button>
                <button type="submit" class="btn-save">Guardar</button>
            </div>
        </form>
    </div>

    <!-- LISTA -->
    <div class="list-card">
        <%
            List<Ingrediente> ingredientes =
                    (List<Ingrediente>) request.getAttribute("ingredientes");
            int contador = 1;

            if (ingredientes != null) {
                for (Ingrediente i : ingredientes) {
        %>
        <div class="item">
            <div class="item-left">
                <div class="badge"><%= contador++ %></div>
                <div class="item-info">
                    <strong><%= i.getNombre() %> (<%= i.getUnidadMedida() %>)</strong><br>
                    <small><%= i.getCosto() %> COP</small>
                </div>
            </div>

            <div class="icons">
                ✏️ 🗑️
            </div>
        </div>
        <%
                }
            }
        %>
    </div>

</div>

</body>
</html>
