public class Empleado extends Persona {
    private String Contrato;
    private String Sueldo;

    public Empleado() {
    }

    public Empleado(String nombre, String apellido, String documento, int edad, String contrato, String sueldo) {
        super(nombre, apellido, documento, edad);
        Contrato = contrato;
        Sueldo = sueldo;
    }

    public String getContrato() {
        return Contrato;
    }

    public void setContrato(String contrato) {
        Contrato = contrato;
    }

    public String getSueldo() {
        return Sueldo;
    }

    public void setSueldo(String sueldo) {
        Sueldo = sueldo;
    }

    @Override
    public String toString() {
        return super.toString() + "Empleado{" +
                "Contrato='" + Contrato + '\'' +
                ", Sueldo='" + Sueldo + '\'' +
                '}';
    }
    @Override
    public String mostrar_info () {
        return "soy un empleado" + ""+ nombre + " " + apellido + " " + documento + " " + edad + "contrato :" + Contrato + "sueldo: " + Sueldo;
    }

}
