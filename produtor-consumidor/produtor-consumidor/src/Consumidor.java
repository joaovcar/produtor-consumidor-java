public class Consumidor extends Thread {
    private String nome;
    private Buffer buffer;

    public Consumidor(String nome, Buffer buffer) {
        this.nome = nome;
        this.buffer = buffer;
    }

    @Override
    public void run() {
        while (true) {
            try {
                Integer id = buffer.remover();
                if (id == null) {
                    break;
                }
                System.out.println(nome + " consumiu o produto " + id);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}