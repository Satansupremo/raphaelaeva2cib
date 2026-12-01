package entidades;

import java.time.LocalDate;

public class SucursalEntity {
    private int id;
    private String nombre;
    private String region;
    private String provincia;
    private String distrito;
    private String direccion;
    private LocalDate fechaRegistro;
    private String gerente;
    private String dniGerente;
    private Boolean abierto;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }
    public String getProvincia() { return provincia; }
    public void setProvincia(String provincia) { this.provincia = provincia; }
    public String getDistrito() { return distrito; }
    public void setDistrito(String distrito) { this.distrito = distrito; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public LocalDate getFechaRegistro() { return fechaRegistro; }
    public void setFechaRegistro(LocalDate fechaRegistro) { this.fechaRegistro = fechaRegistro; }
    public String getGerente() { return gerente; }
    public void setGerente(String gerente) { this.gerente = gerente; }
    public String getDniGerente() { return dniGerente; }
    public void setDniGerente(String dniGerente) { this.dniGerente = dniGerente; }
    public Boolean getAbierto() { return abierto; }
    public boolean isAbierto() { return Boolean.TRUE.equals(abierto); }
    public void setAbierto(Boolean abierto) { this.abierto = abierto; }
}
