import java.util.concurrent.atomic.AtomicInteger;

public class Main {
    public static void main(String[] args) {
        int capacidade = 5;
        int numProdutores = 2;
        int numConsumidores = 2;
        int produtosPorProdutor = 10;
        AtomicInteger geradorId = new AtomicInteger(0);

        Buffer buffer = new Buffer(capacidade);

        Produtor[] produtores = new Produtor[numProdutores];
        for (int i = 0; i < numProdutores; i++) {
            produtores[i] = new Produtor("Produtor" + (i + 1), buffer, produtosPorProdutor, geradorId);
            produtores[i].start();
        }

        Consumidor[] consumidores = new Consumidor[numConsumidores];
        for (int i = 0; i < numConsumidores; i++) {
            consumidores[i] = new Consumidor("Consumidor" + (i + 1), buffer);
            consumidores[i].start();
        }

        for (Produtor p : produtores) {
            try {
                p.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        buffer.finalizarProducao();

        for (Consumidor c : consumidores) {
            try {
                c.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("Todos os produtos foram produzidos e consumidos.");
    }
}