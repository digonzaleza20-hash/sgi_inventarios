package dao;
//1. Importamos las clases necesarias
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import modelos.Usuario;

public class UsuarioDAO {

    // PASO 1 - Generamos el  Atributo de conexión
    // Se guarda la conexión para usarla en todos los métodos
    private Connection conn;
    // PASO 2 - Constructor
    // Recibe la conexión activa que viene desde el Main
    // Así todos los métodos comparten la misma conexión
    public UsuarioDAO(Connection conn) {
        this.conn = conn;
    }

    //3. Creamos el metodo con el cual   INSERTAMOS USUARIOS
    public boolean insertar(Usuario u) {
        String sql = "INSERT INTO usuarios (username, password_hash, full_name) VALUES (?, ?, ?)";
        try {
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, u.getUsername());
            ps.setString(2, u.getPasswordHash());
            ps.setString(3, u.getFullName());

            int filas = ps.executeUpdate();
            if (filas > 0) {
                ResultSet keys = ps.getGeneratedKeys();
                if (keys.next()) {
                    u.setUserId(keys.getInt(1));
                    System.out.println("Usuario insertado con ID: " + u.getUserId());
                }
                return true;
            }
        } catch (SQLException e) {
            System.out.println("Error al insertar usuario: " + e.getMessage());
        }
        return false;
    }

    // 4. Creamos el metodo con el cual  ACTUALIZAMOS USUARIOS
    public boolean actualizar(Usuario u) {
        String sql = "UPDATE usuarios SET username=?, password_hash=?, full_name=? WHERE user_id=?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, u.getUsername());
            ps.setString(2, u.getPasswordHash());
            ps.setString(3, u.getFullName());
            ps.setInt(4, u.getUserId());

            int filas = ps.executeUpdate();
            if (filas > 0) {
                System.out.println("Usuario ID " + u.getUserId() + " actualizado");
                return true;
            } else {
                System.out.println("No se encontro usuario con ID: " + u.getUserId());
            }
        } catch (SQLException e) {
            System.out.println("Error al actualizar usuario: " + e.getMessage());
        }
        return false;
    }

    // 5. Creamos el metodo con el cual ELIMINAMOS USUARIOS
    public boolean eliminar(int id) {
        String sql = "DELETE FROM usuarios WHERE user_id=?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);

            int filas = ps.executeUpdate();
            if (filas > 0) {
                System.out.println("Usuario ID " + id + " eliminado");
                return true;
            } else {
                System.out.println("No se encontro usuario con ID: " + id);
            }
        } catch (SQLException e) {
            System.out.println("Error al eliminar usuario: " + e.getMessage());
        }
        return false;
    }

    // 6. Creamos el metodo donde  LISTAMOS TODOS los cambios hechos.
    public List<Usuario> listarTodos() {
        List<Usuario> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuarios";
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs   = stmt.executeQuery(sql);
            while (rs.next()) {
                Usuario u = new Usuario(
                    rs.getInt("user_id"),
                    rs.getString("username"),
                    rs.getString("password_hash"),
                    rs.getString("full_name")
                );
                lista.add(u);
            }
        } catch (SQLException e) {
            System.out.println("Error al listar usuarios: " + e.getMessage());
        }
        return lista;
    }
}