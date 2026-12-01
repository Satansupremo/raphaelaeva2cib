package dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import database.MySqlConexion;
import entidades.SucursalEntity;

public class SucursalDAO {
    public void registrar(SucursalEntity sucursal) throws SQLException {
        String sql = "INSERT INTO sucursal "
                + "(nombre, region, provincia, distrito, direccion, fecha_registro, gerente, dni_gerente, abierto) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conexion = MySqlConexion.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql)) {
            sentencia.setString(1, sucursal.getNombre().trim());
            sentencia.setString(2, sucursal.getRegion().trim());
            sentencia.setString(3, sucursal.getProvincia().trim());
            sentencia.setString(4, sucursal.getDistrito().trim());
            sentencia.setString(5, sucursal.getDireccion().trim());
            sentencia.setDate(6, Date.valueOf(sucursal.getFechaRegistro()));
            sentencia.setString(7, sucursal.getGerente().trim());
            sentencia.setString(8, sucursal.getDniGerente().trim());
            sentencia.setBoolean(9, sucursal.isAbierto());
            sentencia.executeUpdate();
        }
    }

    public List<SucursalEntity> listar() throws SQLException {
        String sql = "SELECT id, nombre, region, provincia, distrito, direccion, fecha_registro, "
                + "gerente, dni_gerente, abierto FROM sucursal ORDER BY id DESC";
        List<SucursalEntity> sucursales = new ArrayList<>();

        try (Connection conexion = MySqlConexion.obtenerConexion();
             PreparedStatement sentencia = conexion.prepareStatement(sql);
             ResultSet resultado = sentencia.executeQuery()) {
            while (resultado.next()) {
                SucursalEntity sucursal = new SucursalEntity();
                sucursal.setId(resultado.getInt("id"));
                sucursal.setNombre(resultado.getString("nombre"));
                sucursal.setRegion(resultado.getString("region"));
                sucursal.setProvincia(resultado.getString("provincia"));
                sucursal.setDistrito(resultado.getString("distrito"));
                sucursal.setDireccion(resultado.getString("direccion"));
                sucursal.setFechaRegistro(resultado.getDate("fecha_registro").toLocalDate());
                sucursal.setGerente(resultado.getString("gerente"));
                sucursal.setDniGerente(resultado.getString("dni_gerente"));
                sucursal.setAbierto(resultado.getBoolean("abierto"));
                sucursales.add(sucursal);
            }
        }
        return sucursales;
    }
}
