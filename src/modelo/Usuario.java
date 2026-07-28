/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 * ================================================================
 * Clase: Usuario
 * ----------------------------------------------------------------
 * Esta clase representa un usuario dentro del sistema.
 *
 * Aquí defino los datos que tendrá cada usuario, como su cédula,
 * nombre, cargo y contraseña.
 *
 * La clase no realiza operaciones sobre la base de datos; solamente
 * sirve para almacenar y transportar la información de un usuario
 * entre las diferentes clases del proyecto.
 *
 * Autor: Diego Armando Ramirez
 * ================================================================
 */
public class Usuario {

    /*
     * Atributos de la clase.
     * Cada atributo representa una columna de la tabla "usuario"
     * en la base de datos.
     */
    private int cedula;
    private String nombre;
    private String cargo;
    private String password;

    /**
     * Constructor vacío.
     *
     * Lo utilizo cuando necesito crear un objeto sin asignarle
     * información inmediatamente.
     *
     * Más adelante puedo llenar cada atributo utilizando
     * los métodos set().
     */
    public Usuario() {

    }

    /**
     * Constructor con parámetros.
     *
     * Lo utilizo cuando ya conozco toda la información del usuario
     * y deseo crear el objeto completamente lleno desde el inicio.
     *
     * @param cedula Número de identificación del usuario.
     * @param nombre Nombre del usuario.
     * @param cargo Cargo que desempeña.
     * @param password Contraseña de acceso al sistema.
     */
    public Usuario(int cedula, String nombre, String cargo, String password) {

        this.cedula = cedula;
        this.nombre = nombre;
        this.cargo = cargo;
        this.password = password;

    }

    /**
     * Devuelve la cédula del usuario.
     *
     * @return Número de cédula.
     */
    public int getCedula() {
        return cedula;
    }

    /**
     * Permite asignar una nueva cédula al usuario.
     *
     * @param cedula Nueva cédula.
     */
    public void setCedula(int cedula) {
        this.cedula = cedula;
    }

    /**
     * Devuelve el nombre del usuario.
     *
     * @return Nombre del usuario.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Permite modificar el nombre del usuario.
     *
     * @param nombre Nuevo nombre.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Devuelve el cargo del usuario.
     *
     * @return Cargo del usuario.
     */
    public String getCargo() {
        return cargo;
    }

    /**
     * Permite modificar el cargo del usuario.
     *
     * @param cargo Nuevo cargo.
     */
    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    /**
     * Devuelve la contraseña del usuario.
     *
     * @return Contraseña.
     */
    public String getPassword() {
        return password;
    }

    /**
     * Permite modificar la contraseña del usuario.
     *
     * @param password Nueva contraseña.
     */
    public void setPassword(String password) {
        this.password = password;
    }

}