/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.ConexionBD;
import modelo.Usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * ================================================================
 * Clase: UsuarioDAO
 * ----------------------------------------------------------------
 * Esta clase es la encargada de realizar todas las operaciones
 * relacionadas con la tabla "usuario" de la base de datos.
 *
 * Aquí es donde puedo guardar, consultar, actualizar y eliminar
 * información utilizando SQL y JDBC.
 *
 * Mi objetivo es que las demás clases no tengan que escribir
 * consultas SQL directamente, sino que todo se haga desde aquí.
 *
 * Autor: Diego Armando Ramirez
 * ================================================================
 */
public class UsuarioDAO {

    /*
     * Creo un objeto de la clase ConexionBD para poder comunicarme
     * con la base de datos cuando sea necesario.
     */
    private final ConexionBD conexionBD;

    /**
     * Constructor.
     *
     * Cuando creo un UsuarioDAO, automáticamente también creo una
     * conexión con la base de datos.
     */
    public UsuarioDAO() {

        conexionBD = new ConexionBD();

    }

    /**
     * ============================================================
     * MÉTODO GUARDAR USUARIO
     * ============================================================
     *
     * Este método recibe un objeto Usuario y guarda toda su
     * información en la base de datos.
     *
     * @param usuario Objeto que contiene los datos del usuario.
     */
    public void guardarUsuario(Usuario usuario) {

        /*
         * Consulta SQL para insertar un nuevo registro.
         *
         * Los signos ? serán reemplazados posteriormente con los
         * datos del objeto usuario.
         */
        String sql = "INSERT INTO usuario (cedula, nombre, cargo, password) VALUES (?, ?, ?, ?)";

        try {

            /*
             * Obtengo la conexión creada anteriormente.
             */
            Connection conexion = conexionBD.getConexion();

            /*
             * Preparo la consulta SQL.
             * En este momento todavía no se ejecuta.
             */
            PreparedStatement ps = conexion.prepareStatement(sql);

            /*
             * Reemplazo cada signo ? por la información del objeto.
             */
            ps.setInt(1, usuario.getCedula());
            ps.setString(2, usuario.getNombre());
            ps.setString(3, usuario.getCargo());
            ps.setString(4, usuario.getPassword());

            /*
             * Ejecuto la consulta INSERT.
             */
            ps.executeUpdate();

            System.out.println("==================================");
            System.out.println(" Usuario guardado correctamente.");
            System.out.println("==================================");

        } catch (SQLException e) {

            System.out.println("==================================");
            System.out.println(" Error al guardar el usuario.");
            System.out.println("==================================");

            e.printStackTrace();

        }

    }

    /**
     * ============================================================
     * MÉTODO CONSULTAR USUARIO
     * ============================================================
     *
     * Este método busca un usuario utilizando su número de cédula.
     *
     * Si encuentra el usuario, devuelve un objeto completamente
     * lleno con la información encontrada.
     *
     * Si no existe ningún registro con esa cédula,
     * devolverá null.
     *
     * @param cedula Número de identificación del usuario.
     * @return Objeto Usuario o null.
     */
    public Usuario consultarUsuario(int cedula) {

        /*
         * Consulta SQL para buscar un usuario específico.
         */
        String sql = "SELECT * FROM usuario WHERE cedula = ?";

        try {

            /*
             * Obtengo la conexión con la base de datos.
             */
            Connection conexion = conexionBD.getConexion();

            /*
             * Preparo la consulta.
             */
            PreparedStatement ps = conexion.prepareStatement(sql);

            /*
             * Reemplazo el signo ? por la cédula recibida.
             */
            ps.setInt(1, cedula);

            /*
             * Ejecuto la consulta.
             *
             * A diferencia del INSERT, aquí utilizo executeQuery()
             * porque espero recibir información.
             */
            ResultSet rs = ps.executeQuery();

            /*
             * Si la base de datos encontró un registro...
             */
            if (rs.next()) {

                /*
                 * Creo un objeto vacío.
                 */
                Usuario usuario = new Usuario();

                /*
                 * Lleno el objeto con la información obtenida
                 * desde la base de datos.
                 */
                usuario.setCedula(rs.getInt("cedula"));
                usuario.setNombre(rs.getString("nombre"));
                usuario.setCargo(rs.getString("cargo"));
                usuario.setPassword(rs.getString("password"));

                /*
                 * Devuelvo el objeto completamente lleno.
                 */
                return usuario;

            }

        } catch (SQLException e) {

            System.out.println("==================================");
            System.out.println(" Error al consultar el usuario.");
            System.out.println("==================================");

            e.printStackTrace();

        }

        /*
         * Si no encontró ningún usuario, retorno null.
         */
        return null;

    }

}