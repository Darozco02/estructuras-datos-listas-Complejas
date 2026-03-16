package com.mycompany.listas_mejoradas;

/**
 *
 * @author orozc
 */
public class NodoDoble {
    
    private NodoDoble anterior;
    private int dato;
    private NodoDoble siguiente;

    public NodoDoble(int dato) {
        this.dato = dato;
        this.anterior = this.siguiente = null;
    }

    public NodoDoble getAnterior() {
        return anterior;
    }

    public void setAnterior(NodoDoble anterior) {
        this.anterior = anterior;
    }

    public int getDato() {
        return dato;
    }

    public void setDato(int dato) {
        this.dato = dato;
    }

    public NodoDoble getSiguiente() {
        return siguiente;
    }

    public void setSiguiente(NodoDoble siguiente) {
        this.siguiente = siguiente;
    }
    
    
    
    
}
