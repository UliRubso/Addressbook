import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class Addressbook {
    private HashMap<String, String> contactos = new HashMap<>();
    private final String archivo = "contactos.csv";
    public void load(){
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))){
            String linea;
            while ((linea = br.readLine()) !=null){
                String[] partes = linea.split(",");
                if (partes.length == 2) contactos.put(partes[0], partes[1]);
            }

        }catch (IOException e) {
            System.out.println("No hay contactos");
        }
        }
        public void save() {
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo))) {
                for (Map.Entry<String, String> entry : contactos.entrySet()) {
                    bw.write(entry.getKey() + "," + entry.getValue() + "/n");
                }
            } catch (IOException e) {
                System.out.println("Falla al guardar" + e.getMessage());
            }
        }
        public void list() {
            System.out.println("lista de contactos");
            if (contactos.isEmpty()) System.out.println("la agenda esta vacia");
            for (Map.Entry<String, String> entry : contactos.entrySet()) {
                System.out.println(entry.getKey() + ":" + entry.getValue());
            }
        }
        public void create(String tel, String nombre) {
            contactos.put(tel, nombre);
        }
        public void delete(String tel){
        contactos.remove(tel);

            }

        }


