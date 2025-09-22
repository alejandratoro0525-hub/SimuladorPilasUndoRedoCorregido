package editor;

import estructuras.Pila;
import java.util.Scanner;

public class EditorTexto {
    public static void main(String[] args) {
        Pila pilaTexto = new Pila(100);
        Pila pilaUndo = new Pila(100);
        Scanner sc = new Scanner(System.in);
        boolean salir = false;

        while (!salir) {
            System.out.println("\n--- MENÚ ---");
            System.out.println("1. Escribir texto");
            System.out.println("2. Deshacer");
            System.out.println("3. Rehacer");
            System.out.println("4. Mostrar texto");
            System.out.println("5. Salir");
            System.out.print("Opción: ");
            int opcion = sc.nextInt();
            sc.nextLine(); // Limpia el buffer

            switch (opcion) {
                case 1:
                    System.out.print("Escribe una línea: ");
                    String linea = sc.nextLine();
                    pilaTexto.push(linea);
                    pilaUndo = new Pila(100); // Limpia pila de rehacer
                    break;
                case 2:
                    String deshecha = pilaTexto.pop();
                    if (deshecha != null) {
                        pilaUndo.push(deshecha);
                        System.out.println("Texto deshecho: " + deshecha);
                    } else {
                        System.out.println("No hay texto para deshacer.");
                    }
                    break;
                case 3:
                    String rehacer = pilaUndo.pop();
                    if (rehacer != null) {
                        pilaTexto.push(rehacer);
                        System.out.println("Texto rehecho: " + rehacer);
                    } else {
                        System.out.println("No hay acción para rehacer.");
                    }
                    break;
                case 4:
                    System.out.println("Texto actual:");
                    mostrarTexto(pilaTexto);
                    break;
                case 5:
                    salir = true;
                    break;
                default:
                    System.out.println("Opción inválida.");
            }
        }
        sc.close();
    }

    public static void mostrarTexto(Pila pila) {
        Pila auxiliar = new Pila(100);
        while (!pila.isEmpty()) {
            String linea = pila.pop();
            System.out.println(linea);
            auxiliar.push(linea);
        }
        while (!auxiliar.isEmpty()) {
            pila.push(auxiliar.pop());
        }
    }
}
