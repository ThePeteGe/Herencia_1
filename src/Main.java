import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Persona> lstPersona = new ArrayList<>();
        Persona C1 = new Cliente("Pedro", "Lopez", "10001", 23, "Auxiliar", "AUX212");



        Persona E1 = new Empleado( "LORENA", "GIL" , "211212" , 34 , "INDEFINIDO", "23000000");


        lstPersona.add(C1);
        lstPersona.add(E1);

        for (Persona p : lstPersona) {
            System.out.println(p.mostrar_info());
        }
    } }