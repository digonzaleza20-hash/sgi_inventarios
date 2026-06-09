package dao;
//1. Importamos las clases necesarias
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import modelos.Producto;

public class ProductoDAO {
 // PASO 1 - Generamos el  Atributo de conexión
    // Se guarda la conexión para usarla en todos los métodos
    private Connection conn;
 // PASO 2 - Constructor
    // Recibe la conexión activa que viene desde el Main
    // Así todos los métodos comparten la misma conexión
    public ProductoDAO(Connection conn) {
        this.conn = conn;
    }
 //3. Creamos el metodo con el cual   INSERTAMOS Poductos
    public boolean insertar(Producto p) {
        String sql = "INSERT INTO productos (name, code, category, lot) VALUES (?, ?, ?, ?)";
        try {
            PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, p.getName());
            ps.setString(2, p.getCode());
            ps.setString(3, p.getCategory());
            ps.setString(4, p.getLot());

            int filas = ps.executeUpdate();
            if (filas > 0) {
                ResultSet keys = ps.getGeneratedKeys();
                if (keys.next()) {
                    p.setProductId(keys.getInt(1));
                    System.out.println("Producto insertado con ID: " + p.getProductId());
                }
                return true;
            }
        } catch (SQLException e) {
            System.out.println("Error al insertar producto: " + e.getMessage());
        }
        return false;
    }

  // 4. Creamos el metodo con el cual  ACTUALIZAMOS Poductos
    public boolean actualizar(Producto p) {
        String sql = "UPDATE productos SET name=?, code=?, category=?, lot=? WHERE product_id=?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, p.getName());
            ps.setString(2, p.getCode());
            ps.setString(3, p.getCategory());
            ps.setString(4, p.getLot());
            ps.setInt(5, p.getProductId());

            int filas = ps.executeUpdate();
            if (filas > 0) {
                System.out.println("Producto ID " + p.getProductId() + " actualizado");
                return true;
            } else {
                System.out.println("No se encontro producto con ID: " + p.getProductId());
            }
        } catch (SQLException e) {
            System.out.println("Error al actualizar producto: " + e.getMessage());
        }
        return false;
    }

     // 5. Creamos el metodo con el cual ELIMINAMOS productos
    public boolean eliminar(int id) {
        String sql = "DELETE FROM productos WHERE product_id=?";
        try {
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);

            int filas = ps.executeUpdate();
            if (filas > 0) {
                System.out.println("Producto ID " + id + " eliminado");
                return true;
            } else {
                System.out.println("No se encontro producto con ID: " + id);
            }
        } catch (SQLException e) {
            System.out.println("Error al eliminar producto: " + e.getMessage());
        }
        return false;
    }

  // 6. Creamos el metodo donde  LISTAMOS TODOS los cambios hechos.
    public List<Producto> listarTodos() {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT * FROM productos";
        try {
            Statement stmt = conn.createStatement();
            ResultSet rs   = stmt.executeQuery(sql);
            while (rs.next()) {
                Producto p = new Producto(
                    rs.getInt("product_id"),
                    rs.getString("name"),
                    rs.getString("code"),
                    rs.getString("category"),
                    rs.getString("lot")
                );
                lista.add(p);
            }
        } catch (SQLException e) {
            System.out.println("Error al listar productos: " + e.getMessage());
        }
        return lista;
    }
}