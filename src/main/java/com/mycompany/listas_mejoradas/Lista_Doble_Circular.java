package com.mycompany.listas_mejoradas;

/**
 *
 * @author orozc
 */
public class Lista_Doble_Circular {

    private NodoDoble primero;
    private NodoDoble ultimo;

    public Lista_Doble_Circular() {
    }

    public NodoDoble getPrimero() {
        return primero;
    }

    public void setPrimero(NodoDoble primero) {
        this.primero = primero;
    }

    public NodoDoble getUltimo() {
        return ultimo;
    }

    public void setUltimo(NodoDoble ultimo) {
        this.ultimo = ultimo;
    }

    public void insertarOrdenado(int valor) {
        NodoDoble nuevoNodo = new NodoDoble(valor);
        if (this.getPrimero() == null) {
            primero = nuevoNodo; // Apunto el primero a la nueva caja
            ultimo = primero; // Apunta el ultimo al primero
            ultimo.setSiguiente(primero); // Apunta el sgte al primero
            primero.setAnterior(ultimo); // Apunto el anterior al ultimo

            // Caso 2
        } else if (valor <= primero.getDato()) {
            nuevoNodo.setSiguiente(primero); //Amarrar la nueva caja al primero
            primero.setAnterior(nuevoNodo); // Amarro el primero para atras en la nueva caja.
            nuevoNodo.setAnterior(ultimo); // Amarro la caja nueva para atras al ultimo de la lista
            ultimo.setSiguiente(nuevoNodo); // amarro el sgte del ultimo a la nueva caja para que sea circular.
            primero = nuevoNodo; // Muevo el primero al nuevo nodo

            // Caso 3: Elemento a insertar es mayor o igual al ultimo
        } else if (ultimo.getDato() <= valor) {

            ultimo.setSiguiente(nuevoNodo); // Pone el sgte del ultimo apuntando a la nueva caja.
            nuevoNodo.setSiguiente(primero); // Hacerla circular
            nuevoNodo.setAnterior(ultimo); // Amarra la nueva caja para atras
            primero.setAnterior(nuevoNodo); // Hacerla circular en el otro sentido
            ultimo = nuevoNodo; // Mueve la referencia del ultimo al nuevoNodo que es el nuevo agregado.

            // Caso 4: Elemento a insertar es en una posicion interna de la lista    
        } else {
            NodoDoble temp = primero;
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
