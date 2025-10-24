import java.util.concurrent.ExecutionException;

public class ControleEstoque {
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        Estoque estoque = new Estoque(10);

        Runnable tarefa1 = new MovimentacaoEstoque(estoque, 5, true);
        Runnable tarefa2 = new MovimentacaoEstoque(estoque,3, false);
        Runnable tarefa3 = new MovimentacaoEstoque(estoque, 7, true);
        Runnable tarefa4 = new MovimentacaoEstoque(estoque,10, false);
        Runnable tarefa5 = new MovimentacaoEstoque(estoque,23,false);


        Thread thread1 = new Thread(tarefa1, "Funcionario1");
        Thread thread2 = new Thread(tarefa2, "Funcionario2");
        Thread thread3 = new Thread(tarefa3, "Funcionario3");
        Thread thread4 = new Thread(tarefa4, "Funcionario4");
        Thread thread5 = new Thread(tarefa5, "Funcionario5");

        thread1.start();
        thread2.start();
        thread3.start();
        thread4.start();

        thread1.join();
        thread2.join();
        thread3.join();
        thread4.join();

        System.out.println("A quantidade final do estoque e " + estoque.getQuantidade());
    }

}
