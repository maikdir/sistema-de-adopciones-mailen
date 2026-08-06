package org.example.modelo;

public class AdopcionData {
    private int id;
    private int adoptanteId;
    private int mascotaId;
    private int empleadoId;
    private String nombreAdoptante;
    private String nombreMascota;
    private String nombreEmpleado;
    private String fecha;
    private String direccionAdoptante;

    public AdopcionData(int id, int adoptanteId, int mascotaId, int empleadoId,
                        String nombreAdoptante, String nombreMascota, String nombreEmpleado,
                        String fecha, String direccionAdoptante) {
        this.id = id;
        this.adoptanteId = adoptanteId;
        this.mascotaId = mascotaId;
        this.empleadoId = empleadoId;
        this.nombreAdoptante = nombreAdoptante;
        this.nombreMascota = nombreMascota;
        this.nombreEmpleado = nombreEmpleado;
        this.fecha = fecha;
        this.direccionAdoptante = direccionAdoptante;
    }
    public int getId() { return id; }
    public int getAdoptanteId() { return adoptanteId; }
    public int getMascotaId() { return mascotaId; }
    public int getEmpleadoId() { return empleadoId; }
    public String getNombreAdoptante() { return nombreAdoptante; }
    public String getNombreMascota() { return nombreMascota; }
    public String getNombreEmpleado() { return nombreEmpleado; }
    public String getFecha() { return fecha; }
    public String getDireccionAdoptante() { return direccionAdoptante; }

    @Override
    public String toString() {
        return "Adopción #" + id +
                " | Adoptante: " + nombreAdoptante +
                " | Dirección: " + direccionAdoptante +
                " | Mascota: " + nombreMascota +
                " | Empleado: " + nombreEmpleado +
                " | Fecha: " + fecha;
    }

}
