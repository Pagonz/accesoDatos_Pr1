/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.pablo_jimenez_ad1_e1;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputFilter;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author Pablo
 */
public class Pablo_Jimenez_AD1_E1 {

    private static final String usertxt = "user.txt";
    private static final String userdat = "user.dat";
    private static Scanner sc = new Scanner(System.in);
    private static ArrayList<Usuario> listaUsuarios = new ArrayList<>();
    private static boolean cambiosSinGuardar = false;

    public static void main(String[] args) {

        File file = new File(userdat);
        if (file.exists()) {
            cargarUsuarios();

        } else {

            try {
                System.err.println("No hay datos guardados.");
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

        }

        int opcion;
        do {
            menu();
            opcion = sc.nextInt();
            sc.nextLine();
            switch (opcion) {
                case 2:
                    borrarUsuario();
                case 3:
                    cargarUsuarios();
                case 0:
                    if (!salir()) {
                        opcion = -1;
                    }
                default:
                    System.out.println("Opcion no valida");

            }

        } while (opcion != 0);
    }

    private static void menu() {

        System.err.println("\n --- Menu ---");
        System.err.println("1. Agregar un usuario a la list ade usuarios.");
        System.err.println("2. Borrar un usuario de la lsita de usuarios. ");
        System.err.println("3. Guardar la lista de usuarios en un archivo (serialización)");
        System.err.println("4. Cargar la lista de usuarios desde el archivo ( deserialización)");
        System.err.println("5. Mostrar los usuarios en la consola");
        System.err.println("6. Exportar a fichero .txt la lista de usuarios");
        System.err.println("\n");
        System.err.println("0. Salir de la aplicación");

    }

    private static void cargarUsuarios() {

        try (FileInputStream fis = new FileInputStream(userdat); ObjectInputStream ois = new ObjectInputStream(fis)) {

            listaUsuarios = (ArrayList<Usuario>) ois.readObject(); //leo el archivo dat y lo paso a la lista

        } catch (IOException | ClassNotFoundException e) {
            System.out.println(e);
        }

    }

    private static void borrarUsuario() {
        System.out.println("Introduzca el identificador de usuario a borrar: ");
        String id = sc.nextLine().toLowerCase();

        boolean encontrado = listaUsuarios.removeIf(Usuario -> Usuario.getIdentificador().toLowerCase().equals(id));
        //buscamos para borrar de la lista el identificador

        if (encontrado) {
            try {
                System.out.println("Usuario eliminado correctamente");
                Thread.sleep(1000);
            } catch (InterruptedException ex) {
                Logger.getLogger(Pablo_Jimenez_AD1_E1.class.getName()).log(Level.SEVERE, null, ex);
            }
        } else {
            try {
                System.out.println("El identificador no existe en la lista");
                Thread.sleep(1000);
            } catch (InterruptedException ex) {
                Logger.getLogger(Pablo_Jimenez_AD1_E1.class.getName()).log(Level.SEVERE, null, ex);
            }

        }

    }

    private static boolean salir() {

        if (cambiosSinGuardar) {
            System.out.println("Ha habido cambios en el programar que todavia no se han guardado.");
            System.out.println("Si desea guardarlos ejectute la opcion correspondiente del menu.");
            System.out.println("Si sale ahora no se guardaran");
            System.out.println("¿Esta seguro de que desea salir sin guardar?");
            System.out.println("Pulse S/N");

            if (sc.nextLine().toLowerCase().equals("s")) {
                System.out.println("¡Hasta pronto!");
                return true;
            } else {
                return false;
            }
        }
        System.out.println("¡Hasta pronto!");
        return true;
    }

}
