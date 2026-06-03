package models;

public class Caja<T> {

    private T contenido;

    // Constructor vacío
    public Caja() {
    }

    // Constructor con valor inicial
    public Caja(T contenido) {
        this.contenido = contenido;
    }

    // Guardar valor
    public void setContenido(T contenido) {
        this.contenido = contenido;
    }

    // Obtener valor
    public T getContenido() {
        return contenido;
    }

    // Verificar si está vacía
    public boolean estaVacia() {
        return contenido == null;
    }
}