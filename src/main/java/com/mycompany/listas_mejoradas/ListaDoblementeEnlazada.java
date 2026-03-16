package com.mycompany.listas_mejoradas;

/**
 *
 * @author orozc
 */
public class ListaDoblementeEnlazada {

    private NodoDoble primero;

    public ListaDoblementeEnlazada() {
        this.primero = null;
    }

    public NodoDoble getPrimero() {
        return primero;
    }

    public void setPrimero(NodoDoble primero) {
        this.primero = primero;
    }

    // Metodo para insertar ordenadamente
    public void insertaOrdenado(int valor) {
        NodoDoble nuevoNodo = new NodoDoble(valor);
        // Caso 1: Lista vacia
        if (primero == null) {
            primero = nuevoNodo; // Inicializando el primero con la nueva caja. 

            // Caso 2: Elemento a insertar es menor al primero
        } else if (valor < primero.getDato()) {
            nuevoNodo.setSiguiente(primero); //Amarro la nueva cajita al resto de la lista
            primero.setAnterior(nuevoNodo); // Amarro la primera para atras a la nueva caja
            primero = nuevoNodo; // Muevo el primero(actualmente segundo) al nuevo primero 
            
        // Caso 3: Inserta en el medio al final, osea despues del primero    
        } else {
            NodoDoble temp = primero; // Crear un nodo temporal al primero para recorrer la lista
            while (temp.getSiguiente().getDato() < valor) {                
                temp = temp.getSiguiente();
            }
            nuevoNodo.setSiguiente(temp.getSiguiente()); // Amarro el sgte de la caja nueva al que esta despues de temp.
            nuevoNodo.setAnterior(temp); // Amarra la nueva caja para atras
            nuevoNodo.getSiguiente().setAnterior(nuevoNodo); // amarro el sgte de la nueva caja 
            temp.setSiguiente(nuevoNodo); // amarro el temporal a la nueva caja
        } 
    }

}
