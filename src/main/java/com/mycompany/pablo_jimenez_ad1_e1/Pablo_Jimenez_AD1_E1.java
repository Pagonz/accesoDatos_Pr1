/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.pablo_jimenez_ad1_e1;

import java.io.File;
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

        } else {

            try {
                System.err.println("No hay usuarios guardados.");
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
}
