import java.util.LinkedList;

public class Buffer {
    private LinkedList<Integer> fila = new LinkedList<>();
    private int capacidade;
    private boolean producaoFinalizada = false;

    public Buffer(int capacidade) {
        this.capacidade = capacidade;
    }

    public synchronized void adicionar(Integer id) throws InterruptedException {
        while (fila.size() == capacidade) {
            wait();
        }
        fila.add(id);
        notifyAll();
    }

    public synchronized Integer remover() throws InterruptedException {
        while (fila.isEmpty() && !producaoFinalizada) {
            wait();
        }
        if (fila.isEmpty() && producaoFinalizada) {
            return null;
        }
        Integer id = fila.removeFirst();
        notifyAll();
        return id;
    }

    public synchronized void finalizarProducao() {
        producaoFinalizada = true;
        notifyAll();
    }
}