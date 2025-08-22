import java.util.concurrent.atomic.AtomicInteger;

public class Produtor extends Thread {
    private String nome;
    private Buffer buffer;
    private int numProdutos;
    private AtomicInteger geradorId;

    public Produtor(String nome, Buffer buffer, int numProdutos, AtomicInteger geradorId) {
        this.nome = nome;
        this.buffer = buffer;
        this.numProdutos = numProdutos;
        this.geradorId = geradorId;
    }

    @Override
    public void run() {
        for (int i = 0; i < numProdutos; i++) {
            int id = geradorId.getAndIncrement();
            try {
                buffer.adicionar(id);
                System.out.println(nome + " produziu o produto " + id);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
