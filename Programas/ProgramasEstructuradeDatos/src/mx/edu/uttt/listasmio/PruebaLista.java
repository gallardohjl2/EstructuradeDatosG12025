package mx.edu.uttt.listasmio;

public class PruebaLista {
    public static void main(String[] args) {
        Lista lista = new Lista();

        lista.insertarAlFrente(-1);
        lista.insertarAlFrente("Hola");
        lista.imprimir();
    }
}
