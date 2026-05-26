import java.util.Scanner;

public class    ListaOrdenada {

    
    static class NodoPila {
        char dato;
        NodoPila siguiente;

        NodoPila(char dato) {
            this.dato = dato;
            this.siguiente = null;
        }
    }

    static class Pila {
        NodoPila tope;
        int tamanio;

        Pila() {
            tope = null;
            tamanio = 0;
        }

    
        void push(char c) {
            NodoPila nuevo = new NodoPila(c);
            nuevo.siguiente = tope;
            tope = nuevo;
            tamanio++;
        }

        char pop() {
            if (estaVacia()) throw new RuntimeException("Pila vacía");
            char dato = tope.dato;
            tope = tope.siguiente;
            tamanio--;
            return dato;
        }

        boolean estaVacia() {
            return tope == null;
        }
    }


    static class NodoCircular {
        char dato;
        NodoCircular siguiente;

        NodoCircular(char dato) {
            this.dato = dato;
            this.siguiente = null;
        }
    }

    static class ListaCircular {
        NodoCircular ultimo; 
        int tamanio;

        ListaCircular() {
            ultimo = null;
            tamanio = 0;
        }

   
        void agregarAlFinal(char c) {
            NodoCircular nuevo = new NodoCircular(c);
            if (ultimo == null) {
                ultimo = nuevo;
                ultimo.siguiente = ultimo; 
            } else {
                nuevo.siguiente = ultimo.siguiente; 
                ultimo.siguiente = nuevo;           
                ultimo = nuevo;                     
            }
            tamanio++;
        }

       
        char extraerPrimero() {
            if (ultimo == null) throw new RuntimeException("Lista circular vacía");
            NodoCircular cabeza = ultimo.siguiente;
            char dato = cabeza.dato;

            if (ultimo == cabeza) {
                
                ultimo = null;
            } else {
                ultimo.siguiente = cabeza.siguiente;
            }
            tamanio--;
            return dato;
        }

        boolean estaVacia() {
            return ultimo == null;
        }
    }

   
    static boolean esPalindromo(String frase) {
        Pila pila = new Pila();
        ListaCircular listaCircular = new ListaCircular();

       
        String normalizada = frase.toLowerCase().replaceAll("[^a-z0-9áéíóúüñ]", "");

        if (normalizada.isEmpty()) return false;

        
        for (char c : normalizada.toCharArray()) {
            pila.push(c);
            listaCircular.agregarAlFinal(c);
        }

        
        while (!pila.estaVacia() && !listaCircular.estaVacia()) {
            char desdePila    = pila.pop();
            char desdeCircular = listaCircular.extraerPrimero();
            if (desdePila != desdeCircular) {
                return false;
            }
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=================================================");
        System.out.println("   DETECTOR DE PALÍNDROMOS          ");
        System.out.println("   (Usando Pila + Lista Enlazada Circular)        ");
        System.out.println("=================================================");
        System.out.println("\nEstrategia:");
        System.out.println("  1. Cada carácter se agrega a una PILA y a una LISTA CIRCULAR");
        System.out.println("  2. Se extrae de la pila (último) y del frente de la lista (primero)");
        System.out.println("  3. Si todos los pares coinciden → es palíndromo");
        System.out.println("\nEscriba frases para verificar (escriba 'salir' para terminar):");
        System.out.println("-------------------------------------------------");

        while (true) {
            System.out.print("\n>> Ingrese una frase: ");
            String frase = scanner.nextLine();

            if (frase.equalsIgnoreCase("salir")) {
                System.out.println("\nPrograma terminado. ¡Hasta luego!");
                break;
            }

            if (frase.trim().isEmpty()) {
                System.out.println("  [Entrada vacía, intente de nuevo]");
                continue;
            }

            boolean resultado = esPalindromo(frase);
            String normalizada = frase.toLowerCase().replaceAll("[^a-z0-9áéíóúüñ]", "");

            System.out.println("  Frase original : \"" + frase + "\"");
            System.out.println("  Frase analizada: \"" + normalizada + "\"");
            System.out.println("  Resultado      : " + (resultado
                    ? "✓ ES PALÍNDROMO"
                    : "✗ NO es palíndromo"));
        }

        System.out.println("=================================================");
        scanner.close();
    }
}