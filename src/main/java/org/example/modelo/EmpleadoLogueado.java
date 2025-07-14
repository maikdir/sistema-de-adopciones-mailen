package org.example.modelo;

public class EmpleadoLogueado {
    private  static EmpleadoLogueado instance;
    private static Empleado empleado;

    private EmpleadoLogueado() {
    }

    public static EmpleadoLogueado getInstance() {
        if (instance == null) {
            instance = new EmpleadoLogueado();
        }
        return instance;
    }

    public void setEmpleado(Empleado empleado) {
        this.empleado = empleado;
    }
    public Empleado getEmpleado() {
        return empleado;
    }
    public void cerrarSesion(){
        empleado = null;
        instance = null;
    }
    public boolean estaLogueado() {
        return empleado != null;
    }
}
