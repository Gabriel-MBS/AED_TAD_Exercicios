package TDA;

public class Lista{
    private final int[] elementos;
    private int tamanho;


    public Lista() {
        elementos = new int[5];
        tamanho = 0;
    }

    public void inserir(int valor) {
        if (tamanho <= elementos.length) {
            elementos[tamanho] = valor;
            tamanho++;
        } else {
            System.out.println("TAD.Lista cheia!");
        }
    }


    public void mostrar() {
        if (tamanho == 0) {
            System.out.println("TAD.Lista vazia");
        } else {
            System.out.println("Elementos na lista: ");
            for (int i = 0; i < tamanho; i++) {
                System.out.print(elementos[i] + " ");
            }
            System.out.println();
        }
    }


    public static void main(String[] args) {
        Lista lista = new Lista();
        lista.inserir(5);
        lista.inserir(20);
        lista.inserir(35);
        lista.inserir(100);
        lista.inserir(89);
        lista.mostrar();
    }
}