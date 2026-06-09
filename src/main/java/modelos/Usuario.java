package modelos;
// Tabla usuarios en MySQL:
// +-----------------+--------------+
// | user_id         | int PRI AUTO |
// | username        | varchar(50)  |
// | password_hash   | varchar(255) |
// | full_name       | varchar(100) |
// +-----------------+--------------+
public class Usuario {
//PASO 1 - Declarar los atributos que representan las columnas
    private int userId;
    private String username;
    private String passwordHash;
    private String fullName;
//PASO 2 - Generamos el Constructor vacío Java lo necesita internamente en algunas operaciones
    public Usuario() {}
// PASO 3 - Gneramos el Constructor SIN ID, para  insertar usuarios, que se usa cuando vamos a insertar un usuario nuevo
    public Usuario(String username, String passwordHash, String fullName) {
//Paso 3.1 - Asignar cada parámetro a su atributo
        this.username     = username;
        this.passwordHash = passwordHash;
        this.fullName     = fullName;
    }
// PASO 4 - Constructor CON ID, para seleccionar un usuario existente 
    public Usuario(int userId, String username, String passwordHash, String fullName) {
//Paso 4.1 - Asignar todos los parámetros incluyendo el ID
        this.userId       = userId;
        this.username     = username;
        this.passwordHash = passwordHash;
        this.fullName     = fullName;
    }
// PASO 5 - Genermaos los  Getters: métodos para leer los atributos privados
// PASO 6 - Generamos los Setters: métodos para modificar  los atributos privados
public int getUserId()                  { return userId; }
    public void setUserId(int id)           { this.userId = id; }
    public String getUsername()             { return username; }
    public void setUsername(String u)       { this.username = u; }
    public String getPasswordHash()         { return passwordHash; }
    public void setPasswordHash(String p)   { this.passwordHash = p; }
    public String getFullName()             { return fullName; }
    public void setFullName(String f)       { this.fullName = f; }
//PASO 7 - Definimos el toString: define cómo se imprime el objeto
    @Override
    public String toString() {
// Paso 7.1 - Retornar una cadena con los datos principales
        return "Usuario{userId=" + userId + ", username=" + username + ", fullName=" + fullName + "}";
    }
}