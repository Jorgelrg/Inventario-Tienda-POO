

public class ProductoFisico extends Producto{
    //Creamos los atributos de esta clase
    private double peso;

    //constructor
    public ProductoFisico(String nombreProducto, double precioProducto,int stock, double peso){
        //llamamos al constructor de del padre
        super(nombreProducto, precioProducto, stock);
        this.peso = peso;
    }
}
