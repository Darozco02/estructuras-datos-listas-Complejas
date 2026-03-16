package com.mycompany.listas_mejoradas;

/**
 *
 * @author orozc
 */
public class Nodo {
    
    private int dato;
    private Nodo siguiente;

    // Constructor vacio
    public Nodo() {
    }

    // Constructor con el parametro del dato
    public Nodo(int dato) {
        this.dato = dato;
    }

    
    // Getter y setter
    public int getDato() {
        return dato;
    }

    public void setDato(int dato) {
        this.dato = dato;
    }

    public Nodo getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(Nodo siguiente) {
        this.siguiente = siguiente;
    }
    
    
    
}
