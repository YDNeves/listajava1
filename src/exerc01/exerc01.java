package exerc01;

import java.util.Stack;

public class exerc01 {
    public static void main(String[] args) {
        // 1. Cria uma pilha de nomes de documentos
        Stack <String> documentos = new Stack<>();

        // 2. Adiciona os documentos à pilha
        documentos.push("Relatório Financeiro");
        documentos.push("Contrato de Trabalho");
        documentos.push("Relatório de Vendas");
        documentos.push("Plano de Marketing");
        documentos.push("Factura Comercial");

        // 3. Apresenta todos os documentos existentes na pilha
        System.out.println("Documentos na pilha: " + documentos);

        // 4. Consulta o documento que está no topo, sem removê-lo
        System.out.println("Documento no topo (peek): " + documentos.peek());

        // 5. Remove dois documentos da pilha
        System.out.println("Removido 1: " + documentos.pop());
        System.out.println("Removido 2: " + documentos.pop());

        // 6. Adiciona um novo documento chamado Relatório Anual
        documentos.push("Relatório Anual");

        // 7. Verifica se o documento Contrato de Trabalho ainda existe na pilha
        boolean existeContrato = documentos.contains("Contrato de Trabalho");
        System.out.println("Contrato de Trabalho ainda existe? " + existeContrato);

        // 8. Apresenta a quantidade de documentos existentes
        System.out.println("Quantidade de documentos: " + documentos.size());
        System.out.println("A pilha está vazia? " + documentos.isEmpty());

        // 9. Apresenta o conteúdo final da pilha
        System.out.println("Conteúdo final da pilha: " + documentos);
    }
}