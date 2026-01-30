import java.util.Scanner;
public class Main {
    public static void main(String[] arg){
        Addressbook agenda = new Addressbook();
        Scanner leer = new Scanner(System.in);
        int opcion;
        agenda.load();
        do {
            System.out.println("menu agenda");
            System.out.println("1- lista de contactos");
            System.out.println("2- crear contactos");
            System.out.println("3- borrar contacto");
            System.out.println("4- salir y guardar");
            System.out.println("opcion");
            opcion = leer.nextInt();
            leer.nextLine();

            switch (opcion) {
                case 1 -> agenda.list();
                case 2 -> {
                    System.out.println("introduce el numero");
                    String tel = leer.nextLine();
                    System.out.println("introduce el nombre");
                    String nom = leer.nextLine();
                    agenda.create(tel, nom);
                }
                case 3 -> {
                    System.out.print("borrar numero");
                    String telBorrar = leer.nextLine();
                    agenda.delete(telBorrar);
                }
                case 4 -> {
                    agenda.save();
                    System.out.print("saliendo");
                }
                default -> System.out.println("opcion no valida");
            }
        }while (opcion !=4);
            }
        }
