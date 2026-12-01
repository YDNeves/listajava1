package exercicioNos;

public class LEstudante {
    public static void main(String[] args) {

        No primeiro = new No("Ana");
        No segundo = new No("Pedro");
        No terceiro = new No("Carlos");
        primeiro.proximo = segundo;
        segundo.proximo = terceiro;
        No atual = primeiro;
        System.out.println("Lista de estudantes:");
        while (atual != null) {
            System.out.println(atual.nome);
            atual = atual.proximo;
        }
    }
}
