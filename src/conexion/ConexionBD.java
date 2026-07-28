/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * ================================================================
 * Clase: ConexionBD
 * ----------------------------------------------------------------
 * Esta clase es la encargada de realizar la conexión entre mi
 * aplicación Java y la base de datos MariaDB utilizando JDBC.
 *
 * La idea es crear una única conexión para que las demás clases
 * puedan utilizarla cuando necesiten guardar, consultar,
 * actualizar o eliminar información.
 *
 * Autor: Diego Armando Ramirez
 * ================================================================
 */
public class ConexionBD {

    /*
     * URL de la base de datos.
     *
     * localhost  -> La base de datos está instalada en mi computador.
     * 3306       -> Puerto por defecto de MariaDB/MySQL.
     * svp        -> Nombre de la base de datos.
     */
    private final String url = "jdbc:mysql://localhost:3306/svp";

    /*
     * Usuario con el que me conectaré a la base de datos.
     */
    private final String usuario = "root";

    /*
     * Contraseña del usuario.
     * En mi caso está vacía porque estoy trabajando con XAMPP.
     */
    private final String password = "";

    /*
     * Este objeto almacenará la conexión una vez sea creada.
     */
    private Connection conexion;

    /**
     * Constructor de la clase.
     *
     * Cuando se crea un objeto ConexionBD, automáticamente intento
     * conectarme a la base de datos.
     *
     * Si todo sale bien, mostraré un mensaje indicando que la
     * conexión fue exitosa.
     *
     * Si ocurre algún problema, mostraré el error para poder
     * identificar qué sucedió.
     */
    public ConexionBD() {

        try {

            // Intento establecer la conexión con MariaDB.
            conexion = DriverManager.getConnection(url, usuario, password);

            System.out.println("===========================================");
            System.out.println(" Conexión establecida correctamente.");
            System.out.println(" Base de datos: svp");
            System.out.println("===========================================");

        } catch (SQLException e) {

            System.out.println("===========================================");
            System.out.println(" No fue posible conectar con la base de datos.");
            System.out.println(" Revise la configuración de MariaDB.");
            System.out.println("===========================================");

            e.printStackTrace();

        }

    }

    /**
     * Este método devuelve la conexión creada anteriormente.
     *
     * Las demás clases utilizarán este método para comunicarse con
     * la base de datos sin tener que crear una conexión nueva.
     *
     * @return Objeto Connection.
     */
    public Connection getConexion() {

        return conexion;

    }

}