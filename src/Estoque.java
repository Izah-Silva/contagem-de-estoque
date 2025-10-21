public class Estoque {
    private int quantidade;

    public Estoque(int quantidadeInicial) {
        this.quantidade = quantidadeInicial;
    }
    public synchronized void adicionarProduto(int quantidade) {
        this.quantidade += quantidade;
    }
    public synchronized boolean removerProduto(int quantidade) {
        if(quantidade<= this.quantidade) {
            this.quantidade -= quantidade;
            return true;
        } else {
            System.out.println("Quantidade insuficiente no estoque");
            return false;
    }
    }
    public synchronized int getQuantidade() {
        return this.quantidade;
    }

}
