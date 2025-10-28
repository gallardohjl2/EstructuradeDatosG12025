package mx.edu.uttt.listasmio;

import com.sun.security.jgss.GSSUtil;

public class Lista {
    private NodoLista primerNodo;
    private NodoLista ultimoNodo;
    private String nombre;

    public Lista (){
        this("Lista");
    }

    public Lista(String nombre){
        this.nombre = nombre;
        primerNodo = ultimoNodo = null;
    }

    public void insertarAlFrente (Object elementoAInsertar){
        if(estaVacia()){
            primerNodo = ultimoNodo = new NodoLista(elementoAInsertar);
        }else{
            primerNodo = new NodoLista(elementoAInsertar, primerNodo);
        }
    }

    public void insertarAlFinal (Object elementoAInsertar){
        if(estaVacia()){
            primerNodo = ultimoNodo = new NodoLista(elementoAInsertar);
        }else{
            ultimoNodo.siguienteNodo=ultimoNodo = new NodoLista(elementoAInsertar);
        }
    }

    public boolean estaVacia(){
        return primerNodo == null;
    }

    public void imprimir(){
        if(estaVacia()){
            System.out.println("La lista " + this.nombre + " esta vacia");
            return;
        }

        System.out.println("La lista es: " + this.nombre);
        NodoLista aux = primerNodo;

        while(aux != null){
            System.out.print(aux.datos + " -> ");
            aux = aux.siguienteNodo;

        }

    }

}
