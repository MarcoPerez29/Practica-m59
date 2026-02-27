package com.ebac.modulo59;

import com.ebac.modulo59.dto.Direccion;
import com.ebac.modulo59.dto.Telefono;
import com.ebac.modulo59.dto.Usuario;
import com.ebac.modulo59.model.DireccionModel;
import com.ebac.modulo59.model.TelefonoModel;
import com.ebac.modulo59.model.UsuarioModel;

import java.sql.Connection;
import java.sql.SQLException;

public class Contexto {

    static Connection connection;

    public static void main(String[] args) throws SQLException {
        String url = "jdbc:mysql://localhost:3306/modulo59";
        String user = "root";
        String password = "root";

        MysqlConnection mysqlConnection = new MysqlConnection();
        connection = mysqlConnection.getConnection(url, user, password);

        //operacionConUsuarios();
        //operacionConTelefonos();
        operacionConDirecciones();

        connection.close();
    }

    public static void operacionConUsuarios() throws SQLException {
        System.out.println("------- OPERACION CON USUARIOS -------");
        Usuario usuarioMaria = crearUsuario("Maria", 25);
        Usuario usuarioJulian = crearUsuario("Julian", 23);

        UsuarioModel usuarioModel = new UsuarioModel(connection);
        Usuario maria = usuarioModel.save(usuarioMaria);
        Usuario julian = usuarioModel.save(usuarioJulian);

        System.out.println(maria);
        System.out.println(julian);
        System.out.println("--------------------------------------");

        Usuario usuario1EnDB = usuarioModel.getById(1);
        System.out.println(usuario1EnDB);
        Usuario usuario2EnDB = usuarioModel.getById(2);
        System.out.println(usuario2EnDB);
        System.out.println("--------------------------------------");

        Usuario usuarioInexistente = usuarioModel.getById(3);
        System.out.println(usuarioInexistente);
        System.out.println("--------------------------------------");

        usuarioModel.deleteById(2);
        Usuario usuario2Eliminado = usuarioModel.getById(2);
        System.out.println(usuario2Eliminado);
    }

    public static void operacionConTelefonos() throws SQLException {
        System.out.println("------- OPERACION CON TELEFONOS -------");
        Telefono telefono = crearTelefono(1, "55-11111-22222", "celular");

        TelefonoModel telefonoModel = new TelefonoModel(connection);
        telefonoModel.save(telefono);
        Telefono telefonoEnDB = telefonoModel.getById(1);

        System.out.println(telefonoEnDB);
    }

    public static void operacionConDirecciones() throws SQLException {
        System.out.println("------- OPERACION CON DIRECCIONES -------");
        Direccion direccion = crearDireccion(1, "San Agustin", 256, "Guerrero");
        Direccion direccion2 = crearDireccion(2, "Arrollo", 67, "Puebla");
        Direccion updateDireccion = updateDireccion(1, "Reforma", 34, "Monterrey", 1);


        DireccionModel direccionModel = new DireccionModel(connection);
        direccionModel.save(direccion);
        direccionModel.save(direccion2);
        direccionModel.updateById(updateDireccion);
        Direccion direccion1EnDB = direccionModel.getById(1);
        Direccion direccion2EnDB = direccionModel.getById(2);

        System.out.println(direccion1EnDB);
        System.out.println(direccion2EnDB);

        direccionModel.deleteById(2);
        Direccion direccion2Eliminar = direccionModel.getById(2);
        System.out.println(direccion2Eliminar);
    }

    private static Usuario crearUsuario(String nombre, int edad) {
        Usuario usuario = new Usuario();
        usuario.setNombre(nombre);
        usuario.setEdad(edad);

        return usuario;
    }

    private static Telefono crearTelefono(int idUsuario, String numero, String tipo) {
        Telefono telefono = new Telefono();
        telefono.setIdUsuario(idUsuario);
        telefono.setNumero(numero);
        telefono.setTipo(tipo);

        return telefono;
    }

    private static Direccion crearDireccion(int idUsuario, String calle, int numero, String estado) {
        Direccion direccion = new Direccion();
        direccion.setIdUsuario(idUsuario);
        direccion.setCalle(calle);
        direccion.setNumero(numero);
        direccion.setEstado(estado);

        return direccion;
    }

    private static Direccion updateDireccion(int idUsuario, String calle, int numero, String estado, int whereIdDireccion) {
        Direccion direccion = new Direccion();
        direccion.setIdUsuario(idUsuario);
        direccion.setCalle(calle);
        direccion.setNumero(numero);
        direccion.setEstado(estado);
        direccion.setIdDireccion(whereIdDireccion);

        return direccion;
    }
}
