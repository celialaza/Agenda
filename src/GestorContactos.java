import java.util.Scanner;

public class GestorContactos {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        Agenda agenda = new Agenda();
        int opcion;

        do {
        System.out.println("AGENDA DE CONTACTOS");
        System.out.println("===================");
        System.out.println("Seleccione una opción");

        System.out.println("1. Añadir Contacto");
        System.out.println("2. Listar Contacto");
        System.out.println("3. Buscar Contacto");
        System.out.println("4. Salir del programa");
        System.out.println("Seleccione una opcion");
        opcion = sc.nextInt();




        switch (opcion) {
            case 1:
                System.out.println("Ingrese el nombre del contacto:");
                String nombre = sc.next();
                System.out.println("Ingrese el tlf del contacto");
                String tlf = sc.next();
                agenda.añadirContacto(nombre, tlf);
                System.out.println("Contacto insertado");
                break;
                case 2:
                    System.out.println("Listar contactos");
                    agenda.mostrarContactos();
                    break;

                    case 3:
                        System.out.println("Buscar contacto");
                        System.out.println("Ingrese el nombre del contacto");
                        String buscarNombre = sc.next();
                        agenda.buscarContacto(buscarNombre);
                        break;
                        case 4:
                            System.out.println("Saliendo del programa...");
        }

        }while(opcion != 4);
        sc.close();
}
}
