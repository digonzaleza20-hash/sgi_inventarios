package com;
//1. Importamos las clases necesarias de java para JDBC
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {
//2. Definimos los datos de conexion como constantes, como el url de conexio, usuario MySQL y Contraseña
    private static final String URL      = "jdbc:mysql://127.0.0.1:3308/sgi_inventarios?useSSL=false&serverTimezone=UTC";
    private static final String USUARIO  = "root";
    private static final String PASSWORD = "";
//3. Establecemos el metodo que crea y retorna la conexion 
    public static Connection obtenerConexion() {
        Connection conexion = null;
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            conexion = DriverManager.getConnection(URL, USUARIO, PASSWORD);
            System.out.println("Conexion exitosa");
        } catch (ClassNotFoundException e) {
            System.out.println("Driver no encontrado: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Error de conexion: " + e.getMessage());
        }
        return conexion;
    }
//4. Método main solo para probar la conexión
    public static void main(String[] args) {
        obtenerConexion();
    }
}