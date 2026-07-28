/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
 
package principal;

import dao.UsuarioDAO;
import modelo.Usuario;

/**
 * ================================================================
 * Clase: Main
 * ----------------------------------------------------------------
 * Esta es la clase principal de la aplicación.
 *
 * Desde aquí inicia la ejecución del programa y puedo probar que
 * cada uno de los métodos desarrollados funciona correctamente.
 *
 * En esta primera versión voy a consultar un usuario utilizando
 * su número de cédula y mostraré la información encontrada en la
 * consola.
 *
 * Autor: Diego Armando Ramirez
 * ================================================================
 */
public class Main {

    /**
     * Método principal de la aplicación.
     *
     * Todo programa en Java comienza ejecutando este método.
     */
    public static void main(String[] args) {

        /*
         * Creo un objeto de la clase UsuarioDAO.
         *
         * Este objeto será el encargado de comunicarse con la base
         * de datos para realizar las operaciones necesarias.
         */
        UsuarioDAO usuarioDAO = new UsuarioDAO();

        /*
         * Consulto un usuario utilizando su número de cédula.
         *
         * Si la cédula existe en la base de datos, el método
         * devolverá un objeto Usuario con toda la información.
         *
         * Si no existe, devolverá null.
         */
        Usuario usuario = usuarioDAO.consultarUsuario(12345);

        /*
         * Verifico si el usuario fue encontrado.
         */
        if (usuario != null) {

            System.out.println();
            System.out.println("=========================================");
            System.out.println("        USUARIO ENCONTRADO");
            System.out.println("=========================================");

            /*
             * Muestro toda la información obtenida desde
             * la base de datos.
             */
            System.out.println("Cédula   : " + usuario.getCedula());
            System.out.println("Nombre   : " + usuario.getNombre());
            System.out.println("Cargo    : " + usuario.getCargo());
            System.out.println("Password : " + usuario.getPassword());

            System.out.println("=========================================");

        } else {

            /*
             * Si el método devolvió null significa que no encontró
             * ningún usuario con esa cédula.
             */
            System.out.println();
            System.out.println("=========================================");
            System.out.println("Usuario no encontrado.");
            System.out.println("=========================================");

        }

    }

}