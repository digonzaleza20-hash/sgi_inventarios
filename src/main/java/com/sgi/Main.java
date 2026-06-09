package com.sgi;

import java.sql.Connection;

import com.ConexionDB;

import dao.ProductoDAO;
import dao.UsuarioDAO;
import modelos.Producto;
import modelos.Usuario;

public class Main {
    public static void main(String[] args) {
//1. Obetenemos la conexion a la base de datos
        Connection conn = ConexionDB.obtenerConexion();
        // si la conexion falla se detiene el programa
        if (conn == null) return;
//2. Creamos los objetos DAO, que permite ejecutar las operaciones de las tablas
        UsuarioDAO  usuarioDAO  = new UsuarioDAO(conn);
        ProductoDAO productoDAO = new ProductoDAO(conn);

        // ========== USUARIOS ==========
        System.out.println("\n========== USUARIOS ==========");

        // 2.1 Operacion 1 ; Insertar un nuevo usuario segun los datos establecidos
        System.out.println("\n--- Insertando usuario ---");
        Usuario u = new Usuario("jperez", "hash1234", "Juan Perez");
        usuarioDAO.insertar(u);

        // 2.2 Operacion 2 : Listamos todos los usuarios, y retorna una lista con todos los usuarios encontrados 
        System.out.println("\n--- Listando usuarios ---");
        usuarioDAO.listarTodos().forEach(System.out::println);

        // 2.3 Operacion 3: Actualizacion de datos, se usa el user_id para identificar cual registro actualizar 
        System.out.println("\n--- Actualizando usuario ---");
        u.setFullName("Juan Perez Actualizado");
        u.setPasswordHash("newHash5678");
        usuarioDAO.actualizar(u);

        // 2.3.1 Verificamos que la actulizacion se aplico correctamente 
        System.out.println("\n--- Usuarios despues de actualizar ---");
        usuarioDAO.listarTodos().forEach(System.out::println);

        // 2.4 Operacion 4: Eliminar un usuario, se usa el user_id para saber que usuario borrar 
        //System.out.println("\n--- Eliminando usuario ---");
        //usuarioDAO.eliminar(u.getUserId());

        // 2.4.1 verificamos que el registro fue eliminado 
        System.out.println("\n--- Usuarios despues de eliminar ---");
        usuarioDAO.listarTodos().forEach(System.out::println);

        // ========== PRODUCTOS ==========
        System.out.println("\n========== PRODUCTOS ==========");

        // 2.5 Operacion 5 ; Insertar un nuevo producto segun los datos establecidos
        System.out.println("\n--- Insertando producto ---");
        Producto p = new Producto("Laptop Dell", "DELL001", "Tecnologia", "LOTE-A1");
        productoDAO.insertar(p);

        // 2.6 Operacion 6 : Listamos todos los productos, y retorna una lista con todos los usuarios encontrados
        System.out.println("\n--- Listando productos ---");
        productoDAO.listarTodos().forEach(System.out::println);

        // 2.7 Operacion 3: Actualizar un producto existente, se usa el product_id para identificar cual registro actualizar 
        System.out.println("\n--- Actualizando producto ---");
        p.setCategory("Electronica");
        p.setLot("LOTE-B2");
        productoDAO.actualizar(p);

        // 2.7.1 Verificamos que la actulizacion se aplico correctamente
        System.out.println("\n--- Productos despues de actualizar ---");
        productoDAO.listarTodos().forEach(System.out::println);

        // 2.8 Operacion 4: Eliminar un producto, se usa el product_id para saber que producto borrar
        //System.out.println("\n--- Eliminando producto ---");
        //productoDAO.eliminar(p.getProductId());

        // 2.8.1 verificamos que el registro fue eliminado 
        System.out.println("\n--- Productos despues de eliminar ---");
        productoDAO.listarTodos().forEach(System.out::println);
        // 3. FIN DEL PROGRAMA
        // Los registros quedan guardados en la base de datos
        System.out.println("\n========== FIN ==========");
    }
}