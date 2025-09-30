package mx.edu.uttt.ejercicios;

import javax.swing.*;

public class TestProductosVector {
    public static void main(String[] args) {
        iniciar();
    }

    public static void iniciar(){
        int tamanio  = Integer.parseInt
                (JOptionPane.showInputDialog("Introduce el número de Productos"));
        ProductosVector pv = new ProductosVector(tamanio);

        String opcion = "";
        boolean sentinel = true;
        do {
            opcion = JOptionPane.showInputDialog(menu());

            switch (opcion){
                case "1":
                    if(!pv.estalleno())
                    pv.llenarArreglo(llenarProducto());
                    else
                        JOptionPane.showMessageDialog
                                (null,
                                        "El vector esta lleno");
                    break;
                case "2":
                    JOptionPane.showMessageDialog
                            (null,pv.imprimir());
                    break;
                case "3":
                    sentinel = false;
                    JOptionPane.showMessageDialog(null,
                            "Gracias por todo");
                    break;
                default:
                    JOptionPane.showMessageDialog(null, "Opción no valida");
            }
        }while(sentinel);
    }

    public static String menu (){
        return "Menu Principal\n1)Agregar Producto\n" +
                "2)Imprimir Productos\n" +
                "3)Salir\nElegir Opción: ";
    }

    public static Producto llenarProducto (){
           // Crea el objeto de producto
           Producto producto = new Producto();

           // Solicitar los valores de las variables de instancia
           String nombre = JOptionPane.showInputDialog
                   ("Introduce el nombre del producto");
           int existencia =Integer.parseInt(JOptionPane.showInputDialog("Introduce la existencia"));
           double precio = Double.parseDouble
                   (JOptionPane.showInputDialog("Introduce el precio"));
           //Asignan los valores a las variables de instancia del
           // objeto producto
           producto.setNombre(nombre);
           producto.setExistencia(existencia);
           producto.setPrecio(precio);

           return producto;
    }
}
