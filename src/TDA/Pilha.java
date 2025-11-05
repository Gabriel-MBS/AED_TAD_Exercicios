package TDA;

public class Pilha {
    private final int[] elementos;
    private int topo;


    public Pilha() {
        elementos = new int[5];
        topo = -1;
    }

    public void empilhar(int valor) {
        if(topo < elementos.length - 1) {
            topo++;
            elementos[topo] = valor;
            System.out.println("Empilhado: " + valor);
        } else {
            System.out.println("Pilha Cheia!");
        }
    }

    public int desempilhar() {
        if (topo >= 0) {
            int valor = elementos[topo];
            topo--;
            System.out.println("Desempilhado: " + valor);
            return valor;
        } else {
            System.out.println("Pilha vazia!");
            return -1;
        }
    }

    public void mostrar() {
        if (topo == -1) {
            System.out.println("A pilha está vazia.");
        } else {
            System.out.print("Pilha (topo > base): ");
            for (int i = topo; i >= 0; i--){
                System.out.print(elementos[i] + " ");
            }
            System.out.println();
        }
    }


    public static void main(String[] args) {
        Pilha pilha = new Pilha();

        pilha.empilhar(5);
        pilha.empilhar(15);
        pilha.empilhar(25);
        pilha.empilhar(35);
        pilha.empilhar(45);
        pilha.empilhar(55);

        pilha.mostrar();

        pilha.desempilhar();
    }
}