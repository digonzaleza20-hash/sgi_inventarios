package modelos;
// Tabla productos en MySQL:
// +------------+--------------+
// | product_id | int PRI AUTO |
// | name       | varchar(100) |
// | code       | varchar(50)  |
// | category   | varchar(50)  |
// | lot        | varchar(50)  |
// +------------+--------------+
public class Producto {
// PASO 1 - Declarar los atributos que representan las columnas
    private int productId;
    private String name;
    private String code;
    private String category;
    private String lot;
//PASO 2 - Generamos el Constructor vacío Java lo necesita internamente en algunas operaciones
    public Producto() {}
// PASO 3 - Gneramos el Constructor SIN ID, para  insertar productos, que se usa cuando vamos a insertar un producto nuevo
    public Producto(String name, String code, String category, String lot) {
//Paso 3.1 - Asignar cada parámetro a su atributo
        this.name     = name;
        this.code     = code;
        this.category = category;
        this.lot      = lot;
    }
// PASO 4 - Constructor CON ID, para seleccionar un producto existente 
    public Producto(int productId, String name, String code, String category, String lot) {
//Paso 4.1 - Asignar todos los parámetros incluyendo el ID
        this.productId = productId;
        this.name      = name;
        this.code      = code;
        this.category  = category;
        this.lot       = lot;
    }
// PASO 5 - Genermaos los  Getters: métodos para leer los atributos privados
// PASO 6 - Generamos los Setters: métodos para modificar  los atributos privados
    public int getProductId()               { return productId; }
    public void setProductId(int id)        { this.productId = id; }
    public String getName()                 { return name; }
    public void setName(String n)           { this.name = n; }
    public String getCode()                 { return code; }
    public void setCode(String c)           { this.code = c; }
    public String getCategory()             { return category; }
    public void setCategory(String c)       { this.category = c; }
    public String getLot()                  { return lot; }
    public void setLot(String l)            { this.lot = l; }
//PASO 7 - Definimos el toString: define cómo se imprime el objeto
    @Override
    public String toString() {
// Paso 7.1 - Retornar una cadena con los datos principales
        return "Producto{productId=" + productId + ", name=" + name + ", code=" + code + ", category=" + category + "}";
    }
}