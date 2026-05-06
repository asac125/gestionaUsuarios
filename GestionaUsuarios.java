package Principal;

import java.io.*;
import java.util.*;

public class GestionaUsuarios {

    private static final String FICHERO = "usuarios.txt";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("\n--- MENÚ DE USUARIOS ---");
            System.out.println("1. Registrar usuario");
            System.out.println("2. Leer usuarios");
            System.out.println("3. Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1 -> registrarUsuario(sc);
                case 2 -> leerUsuarios();
                case 3 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción no válida");
            }

        } while (opcion != 3);
    }


    // Registrar usuario sin duplicados
    private static void registrarUsuario(Scanner sc) {
        System.out.print("Introduce el nombre del usuario: ");
        String nombre = sc.nextLine().trim();

        // Cargar usuarios existentes
        List<String> usuarios = cargarUsuarios();

        // Evitar duplicados
        if (usuarios.contains(nombre)) {
            System.out.println("El usuario ya existe.");
            return;
        }

        // Guardar usuario nuevo
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FICHERO, true))) {
            writer.write(nombre);
            writer.newLine();
            System.out.println("Usuario registrado correctamente.");
        } catch (IOException e) {
            System.out.println("Error al escribir en el fichero: " + e.getMessage());
        }
    }


    // Leer usuarios
    private static void leerUsuarios() {
        File archivo = new File(FICHERO);

        if (!archivo.exists()) {
            System.out.println("No hay usuarios registrados.");
            return;
        }

        System.out.println("\n--- LISTA DE USUARIOS ---");

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println("- " + linea);
            }
        } catch (IOException e) {
            System.out.println("Error al leer el fichero: " + e.getMessage());
        }
    }


    // Cargar usuarios en una lista
    private static List<String> cargarUsuarios() {
        List<String> lista = new ArrayList<>();
        File archivo = new File(FICHERO); 

        if (!archivo.exists()) return lista;   // Devuelve la lista vacía

        try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                lista.add(linea.trim());
            }
        } catch (IOException e) {
            System.out.println("Error al cargar usuarios: " + e.getMessage());
        }

        return lista; // Devuelve la lista
    }
}

