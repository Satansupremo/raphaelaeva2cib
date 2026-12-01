<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List, entidades.SucursalEntity" %>
<%!
    private String escaparHtml(Object valor) {
        if (valor == null) return "";
        return valor.toString().replace("&", "&amp;").replace("<", "&lt;")
                .replace(">", "&gt;").replace("\"", "&quot;").replace("'", "&#39;");
    }
%>
<%
    if (request.getAttribute("sucursales") == null
            && request.getAttribute("errores") == null
            && request.getAttribute("errorGeneral") == null) {
        request.getRequestDispatcher("/sucursales").forward(request, response);
        return;
    }
    List<SucursalEntity> sucursales = (List<SucursalEntity>) request.getAttribute("sucursales");
    List<String> errores = (List<String>) request.getAttribute("errores");
    String errorGeneral = (String) request.getAttribute("errorGeneral");
%>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Gestion de sucursales | Bembos</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light font-monospace">
<nav class="navbar navbar-dark bg-danger shadow-sm">
    <div class="container">
        <a class="navbar-brand fw-bold" href="<%= request.getContextPath() %>/">BEMBOS</a>
        <span class="navbar-text text-white">Administracion de sucursales</span>
    </div>
</nav>
<main class="container py-4 py-lg-5">
    <div class="mb-4">
        <h1 class="h3 fw-bold mb-1">Sucursales a nivel nacional</h1>
        <p class="text-secondary mb-0">Registra y consulta los locales y sus gerentes asignados.</p>
    </div>

    <% if (errores != null && !errores.isEmpty()) { %>
    <div class="alert alert-danger" role="alert">
        <strong>Revisa los siguientes campos:</strong>
        <ul class="mb-0 mt-2">
            <% for (String error : errores) { %><li><%= escaparHtml(error) %></li><% } %>
        </ul>
    </div>
    <% } %>
    <% if (errorGeneral != null) { %>
    <div class="alert alert-danger" role="alert"><%= escaparHtml(errorGeneral) %></div>
    <% } %>

    <section class="card border-0 rounded-4 shadow-sm mb-4">
        <div class="card-body p-4">
            <h2 class="h5 fw-bold mb-3">Registrar sucursal</h2>
            <form action="<%= request.getContextPath() %>/sucursales" method="post">
                <div class="row g-3">
                    <div class="col-md-6">
                        <label for="nombre" class="form-label">Nombre de la sucursal *</label>
                        <input id="nombre" name="nombre" class="form-control" maxlength="120" required>
                    </div>
                    <div class="col-md-6">
                        <label for="region" class="form-label">Region *</label>
                        <input id="region" name="region" class="form-control" maxlength="100" required>
                    </div>
                    <div class="col-md-4">
                        <label for="provincia" class="form-label">Provincia *</label>
                        <input id="provincia" name="provincia" class="form-control" maxlength="100" required>
                    </div>
                    <div class="col-md-4">
                        <label for="distrito" class="form-label">Distrito *</label>
                        <input id="distrito" name="distrito" class="form-control" maxlength="100" required>
                    </div>
                    <div class="col-md-4">
                        <label for="direccion" class="form-label">Direccion *</label>
                        <input id="direccion" name="direccion" class="form-control" maxlength="200" required>
                    </div>
                    <div class="col-md-6">
                        <label for="gerente" class="form-label">Gerente asignado *</label>
                        <input id="gerente" name="gerente" class="form-control" maxlength="120" required>
                    </div>
                    <div class="col-md-3">
                        <label for="dniGerente" class="form-label">DNI del gerente *</label>
                        <input id="dniGerente" name="dniGerente" class="form-control" inputmode="numeric"
                               pattern="[0-9]{8}" minlength="8" maxlength="8" required
                               title="Ingresa exactamente 8 digitos">
                    </div>
                    <div class="col-md-3">
                        <label for="abierto" class="form-label">Estado *</label>
                        <select id="abierto" name="abierto" class="form-select" required>
                            <option value="true" selected>Abierto</option>
                            <option value="false">Cerrado</option>
                        </select>
                    </div>
                    <div class="col-12 d-flex align-items-center justify-content-between flex-wrap gap-2">
                        <small class="text-secondary">La fecha de registro se asigna automaticamente al guardar.</small>
                        <button type="submit" class="btn btn-danger px-4">Registrar sucursal</button>
                    </div>
                </div>
            </form>
        </div>
    </section>

    <section class="card border-0 rounded-4 shadow-sm">
        <div class="card-body p-4">
            <div class="d-flex justify-content-between align-items-center mb-3">
                <h2 class="h5 fw-bold mb-0">Sucursales registradas</h2>
                <span class="badge text-bg-secondary"><%= sucursales == null ? 0 : sucursales.size() %></span>
            </div>
            <div class="table-responsive">
                <table class="table table-hover align-middle mb-0">
                    <thead class="table-light text-nowrap">
                    <tr>
                        <th>Nombre</th><th>Ubicacion</th><th>Direccion</th><th>Gerente</th>
                        <th>DNI</th><th>Registro</th><th>Estado</th>
                    </tr>
                    </thead>
                    <tbody>
                    <% if (sucursales == null || sucursales.isEmpty()) { %>
                    <tr><td colspan="7" class="text-center text-secondary py-4">Aun no hay sucursales registradas.</td></tr>
                    <% } else { for (SucursalEntity s : sucursales) { %>
                    <tr>
                        <td class="fw-semibold"><%= escaparHtml(s.getNombre()) %></td>
                        <td><%= escaparHtml(s.getDistrito()) %>, <%= escaparHtml(s.getProvincia()) %>, <%= escaparHtml(s.getRegion()) %></td>
                        <td><%= escaparHtml(s.getDireccion()) %></td>
                        <td><%= escaparHtml(s.getGerente()) %></td>
                        <td><%= escaparHtml(s.getDniGerente()) %></td>
                        <td><%= escaparHtml(s.getFechaRegistro()) %></td>
                        <td>
                            <% if (s.isAbierto()) { %><span class="badge text-bg-success">Abierto</span>
                            <% } else { %><span class="badge text-bg-secondary">Cerrado</span><% } %>
                        </td>
                    </tr>
                    <% } } %>
                    </tbody>
                </table>
            </div>
        </div>
    </section>
</main>
</body>
</html>
