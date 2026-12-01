package servlet;

import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import dao.SucursalDAO;
import entidades.SucursalEntity;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/sucursales")
public class SucursalServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private final SucursalDAO sucursalDAO = new SucursalDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        cargarListado(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        SucursalEntity sucursal = new SucursalEntity();
        sucursal.setNombre(request.getParameter("nombre"));
        sucursal.setRegion(request.getParameter("region"));
        sucursal.setProvincia(request.getParameter("provincia"));
        sucursal.setDistrito(request.getParameter("distrito"));
        sucursal.setDireccion(request.getParameter("direccion"));
        sucursal.setFechaRegistro(LocalDate.now());
        sucursal.setGerente(request.getParameter("gerente"));
        sucursal.setDniGerente(request.getParameter("dniGerente"));
        String estado = request.getParameter("abierto");
        if ("true".equals(estado)) {
            sucursal.setAbierto(Boolean.TRUE);
        } else if ("false".equals(estado)) {
            sucursal.setAbierto(Boolean.FALSE);
        }

        List<String> errores = validarSucursal(sucursal);
        if (!errores.isEmpty()) {
            request.setAttribute("errores", errores);
            cargarListado(request, response);
            return;
        }

        try {
            sucursalDAO.registrar(sucursal);
            response.sendRedirect(request.getContextPath() + "/index.jsp");
        } catch (SQLException e) {
            getServletContext().log("No se pudo registrar la sucursal.", e);
            request.setAttribute("errorGeneral",
                    "No se pudo guardar la sucursal. Verifica la conexion y la configuracion de MySQL.");
            cargarListado(request, response);
        }
    }
    
    private List<String> validarSucursal(SucursalEntity sucursal) {
        List<String> errores = new ArrayList<>();
        validarRequerido(sucursal.getNombre(), "El nombre de la sucursal", errores);
        validarRequerido(sucursal.getRegion(), "La region", errores);
        validarRequerido(sucursal.getProvincia(), "La provincia", errores);
        validarRequerido(sucursal.getDistrito(), "El distrito", errores);
        validarRequerido(sucursal.getDireccion(), "La direccion", errores);
        validarRequerido(sucursal.getGerente(), "El gerente", errores);
        validarRequerido(sucursal.getDniGerente(), "El DNI del gerente", errores);

        if (sucursal.getFechaRegistro() == null) {
            errores.add("La fecha de registro es obligatoria.");
        }
        String dniGerente = sucursal.getDniGerente();
        if (dniGerente != null && !dniGerente.trim().isEmpty()
                && !dniGerente.trim().matches("\\d{8}")) {
            errores.add("El DNI del gerente debe contener exactamente 8 digitos.");
        }
        if (sucursal.getAbierto() == null) {
            errores.add("El estado de la sucursal es obligatorio.");
        }
        return errores;
    }

    private void validarRequerido(String valor, String campo, List<String> errores) {
        if (valor == null || valor.trim().isEmpty()) {
            errores.add(campo + " es obligatorio.");
        }
    }

    private void cargarListado(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            request.setAttribute("sucursales", sucursalDAO.listar());
        } catch (SQLException e) {
            getServletContext().log("No se pudo listar las sucursales.", e);
            request.setAttribute("errorGeneral",
                    "No se pudo cargar el listado. Verifica la conexion y la configuracion de MySQL.");
        }
        request.getRequestDispatcher("/index.jsp").forward(request, response);
    }
}
