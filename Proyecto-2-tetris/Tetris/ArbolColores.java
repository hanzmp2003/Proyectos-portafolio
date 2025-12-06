package Tetris;

/**
 * La clase ArbolColores implementa un árbol binario de búsqueda para almacenar colores y sus frecuencias,
 * y proporciona un método para calcular el puntaje basado en la estructura del árbol.
 * 
 * @author Hanz Madrigal Porras, C4G754
 * @author Chun Ping Liu Li, C5G492
 * @author Emanuel Sancho Sánchez, C07332
 * @author Jefferson Emanuel Miranda Sabala, C24874
 *
 * @version 1.0 
 */
public class ArbolColores {

    private NodoColor raiz;

    private class NodoColor{
        String color;
        int frecuencia;
        NodoColor izq;
        NodoColor der;
        public NodoColor(String color, int frecuencia){
            this.color = color;
            this.frecuencia = frecuencia;
        }
    }

    public ArbolColores(){
        this.raiz = null;
    }

    public int puntaje(){
        return calculoPuntaje(raiz, 10); // Valor inicial de los puntos.
    }

    public void insertar(String color, int frecuencia){
        raiz = insertarR(raiz,color,frecuencia);
    }

    private NodoColor insertarR(NodoColor nodo, String color, int frecuencia){
        if (nodo == null) {
            return new NodoColor(color, frecuencia);
        }

        if (frecuencia > nodo.frecuencia) {
            nodo.der = insertarR(nodo.der,color,frecuencia);
        } else {
            nodo.izq = insertarR(nodo.izq,color,frecuencia);
        }

        return nodo;
    }

    private int calculoPuntaje(NodoColor nodo, int valor) {
        if (nodo == null){
            return 0;
        }
        int actual = nodo.frecuencia * valor;
        int izq = calculoPuntaje(nodo.izq, valor + 2);
        int der = calculoPuntaje(nodo.der, valor - 2);
        return actual + izq + der;
    }

}

