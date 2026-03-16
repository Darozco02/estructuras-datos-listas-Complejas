package com.mycompany.listas_mejoradas;

/**
 *
 * @author orozc
 */
public class Lista_Circular {

    private Nodo primero;
    private Nodo ultimo;

    public Lista_Circular() {
        this.primero = null;
        this.ultimo = null;
    }

    // Getter y Setter
    public Nodo getPrimero() {
        return primero;
    }

    public void setPrimero(Nodo primero) {
        this.primero = primero;
    }

    public Nodo getUltimo() {
        return ultimo;
    }

    public void setUltimo(Nodo ultimo) {
        this.ultimo = ultimo;
    }

    // Insertar elementos
    public void insertarOrdenado(int valor) {
        Nodo nuevoNodo = new Nodo(valor);
        // Caso 1: Lista esta vacia
        if (this.getPrimero() == null) {
            primero = nuevoNodo; // pongo a apuntar el primero a la nueva caja
            ultimo = primero; // Igualo el ultimo con el primero
            ultimo.setSiguiente(primero); // Lo hago circular, hace que el ultimo apunte al primero

            // Caso 2: El elemento a insertar es menor al primero. insertar a la izq.    
        } else if (valor <= primero.getDato()) {
            nuevoNodo.setSiguiente(primero); // Amarra el nodo al primero
            primero = nuevoNodo; // Mueve el primero al nuevo primero
            ultimo.setSiguiente(primero); // Liga el ultimo al nuevo primero. para hacerla circular.

            // Caso 3: El elemento a insertar es mayor o = al ultimo
        } else if (ultimo.getDato() <= valor) {
            ultimo.setSiguiente(nuevoNodo); // Amarra el ultimo a la nueva caja (nodo)
            ultimo = nuevoNodo; // Mueve el ultimo 
            ultimo.setSiguiente(primero); // Liga el ultimo al priemro para hacerlo circular

            // Caso 4: El elemento a insertar va en una posicion interna de la lista   
        } else {
            Nodo temp = primero;
            while (temp.getSiguiente().getDato() < valor) {
                temp = temp.getSiguiente();
            }
            nuevoNodo.setSiguiente(temp.getSiguiente()); // Amarra la nueva caja 
            temp.setSiguiente(nuevoNodo); // Amarro el temporal al nuevo siguiente.
        }

    }

}
