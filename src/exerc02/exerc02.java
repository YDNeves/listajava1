package exerc02;

import java.util.LinkedList;
import java.util.Queue;

public class exerc02 {
    public static void main(String[] args) {
        // 1. Cria uma fila de nomes de clientes
        Queue<String> filaClientes = new LinkedList<>();

        // 2. Adiciona os clientes à fila
        filaClientes.offer("António");
        filaClientes.offer("Maria");
        filaClientes.offer("Pedro");
        filaClientes.offer("Carlos");
        filaClientes.offer("Yoane");

        // 3. Apresenta todos os clientes que aguardam atendimento
        System.out.println("Clientes na fila: " + filaClientes);

        // 4. Consulta o próximo cliente a ser atendido, sem removê-lo
        System.out.println("Próximo cliente (peek): " + filaClientes.peek());

        // 5. Atende dois clientes, removendo-os da fila
        System.out.println("Atendido 1: " + filaClientes.poll());
        System.out.println("Atendido 2: " + filaClientes.poll());

        // 6. Adiciona mais dois clientes: Manuel e Fernando
        filaClientes.offer("Manuel");
        filaClientes.offer("Fernando");

        // 7. Verifica se o cliente Pedro ainda está na fila
        boolean pedroNaFila = filaClientes.contains("Yoane");
        System.out.println("Yoane ainda está na fila? " + pedroNaFila);

        // 8. Apresenta a quantidade de clientes que aguardam atendimento
        System.out.println("Quantidade de clientes na fila: " + filaClientes.size());
        System.out.println("A fila está vazia? " + filaClientes.isEmpty());

        // 9. Apresenta o conteúdo final da fila
        System.out.println("Conteúdo final da fila: " + filaClientes);
    }
}