import java.util.ArrayList;

public class Agenda {
    private ArrayList<Contacto> contactos = new ArrayList<>();
    public void añadirContacto(String nombre, String tlf) {
        contactos.add(new Contacto(nombre, tlf));
        System.out.println("Contacto añadido");
    }
    public void mostrarContactos() {
        if (contactos.isEmpty()) {
            System.out.println("No hay contactos");
        }else{

        for (Contacto contacto : contactos) {
            System.out.println("-" +contacto);
        }}
    }
    public void buscarContacto(String nombre) {
        boolean encontrado = false;
        for (Contacto contacto : contactos) {
            if (contacto.getNombre().equalsIgnoreCase(nombre)) {
                System.out.println("Contacto encontrado" + contacto);
                encontrado = true;
                break;
            }
        }
        if (!encontrado) {
            System.out.println("Contacto no encontrado");
        }
    }



}
