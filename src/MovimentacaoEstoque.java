public class MovimentacaoEstoque implements Runnable {
    private Estoque estoque;
    private int quantidade;
    private boolean adicionar;

    public MovimentacaoEstoque(Estoque estoque, int quantidade, boolean adicionar) {
        this.estoque = estoque;
        this.quantidade = quantidade;
        this.adicionar = adicionar;
    }


    @Override
    public void run() {
        if (adicionar) {
            estoque.adicionarProduto(quantidade);
            System.out.println(Thread.currentThread().getName() + "adicionou" + quantidade);
        } else {
            estoque.removerProduto(quantidade);
            System.out.println(Thread.currentThread().getName() + "removeu" + quantidade);
        }
    }
}