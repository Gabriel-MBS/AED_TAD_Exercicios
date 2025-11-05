package TDA;

public class Fila{
    private int [] elementos;
    private int frente;
    private int tras;
    private int tamanho;

    public Fila() {
        elementos = new int[5];
        frente = 0;
        tras = -1;
        tamanho = 0;
    }


    public void enfileirar(int valor) {
        if (tamanho < elementos.length) {
            tras = (tras +1) % elementos.length;
            elementos[tras] = valor;
            tamanho++;
            System.out.println("Enfileirado: " + valor);
        } else {
            System.out.println("Fila Cheia!");
        }
    }

    public int desenfileirar() {
        if (tamanho > 0) {
            int valor = elementos[frente];
            frente = (frente + 1) % elementos.length;
            tamanho--;
            System.out.println("Desenfileirando: " + valor);
            return valor;
        } else {
            System.out.println("Fila vazia!");
            return -1;
        }
    }

    public void mostrar() {
        if (tamanho == 0) {
            System.out.println("A fila está vazia.");
        } else {
            System.out.print("Fila (Frente > trás): ");
            for (int i = 0; i < tamanho; i++) {
                int indice = (frente + i) % elementos.length;
                System.out.print(elementos[indice] + " ");
            }
            System.out.println();
        }
    }


    public static void main(String[] args) {
        Fila fila = new Fila();

        fila.enfileirar(5);
        fila.enfileirar(15);
        fila.enfileirar(25);
        fila.enfileirar(35);
        fila.enfileirar(45);
        fila.enfileirar(55);

        fila.desenfileirar();

        fila.mostrar();

        fila.enfileirar(100);

        fila.mostrar();
    }
}