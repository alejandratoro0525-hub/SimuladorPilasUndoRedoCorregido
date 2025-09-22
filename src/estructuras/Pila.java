package estructuras;

public class Pila {
    private Nodo[] datos;
    private int tope;

    public Pila(int tamano) {
        datos = new Nodo[tamano];
        tope = 0;
    }

    public void push(String dato) {
        if (tope < datos.length) {
            datos[tope] = new Nodo(dato);
            tope++;
        } else {
            System.out.println("La pila está llena.");
        }
    }

    public String pop() {
        if (tope > 0) {
            tope--;
            return datos[tope].getDato(); // ✅ Usamos el método público
        }
        return null;
    }

    public String peek() {
        if (tope > 0) {
            return datos[tope - 1].getDato(); // ✅ Usamos el método público
        }
        return null;
    }

    public boolean isEmpty() {
        return tope == 0;
    }
}
