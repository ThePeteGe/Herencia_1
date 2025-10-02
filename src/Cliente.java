public class Cliente extends Persona {
    private String CATEGORIA;
    private String CODIGO;

    public Cliente() {
    }


    public Cliente(String nombre, String apellido, String documento, int edad, String CATEGORIA, String CODIGO) {
        super(nombre, apellido, documento, edad);
        this.CATEGORIA = CATEGORIA;
        this.CODIGO = CODIGO;
    }

    public String getCODIGO() {
        return CODIGO;
    }

    public void setCODIGO(String CODIGO) {
        this.CODIGO = CODIGO;
    }

    public String getCATEGORIA() {
        return CATEGORIA;
    }

    public void setCATEGORIA(String CATEGORIA) {
        this.CATEGORIA = CATEGORIA;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "CATEGORIA='" + CATEGORIA + '\'' +
                ", CODIGO='" + CODIGO + '\'' +
                '}';
    }
    @Override
    public String mostrar_info () {
        return "soy un cliente"+ "" +nombre + " " + apellido + " " + documento + " " + edad + "categoria :" + CATEGORIA + "CODIGO: " + CODIGO;
    }
}
