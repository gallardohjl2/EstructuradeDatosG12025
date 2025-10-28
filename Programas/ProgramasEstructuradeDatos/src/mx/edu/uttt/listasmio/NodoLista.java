package mx.edu.uttt.listasmio;

public class NodoLista {

    Object datos;
    NodoLista siguienteNodo;

    // El constructor crea un objeto NodoLista
    // que hace referencia al objeto

    public NodoLista(Object dato){
        this(dato, null);
    }

    public NodoLista (Object datos, NodoLista nodo){
        this.datos = datos;
        this.siguienteNodo = nodo;
    }

    public Object getDatos(){
        return datos;
    }

    public NodoLista getSiguienteNodo(){
        return getSiguienteNodo();
    }
}
