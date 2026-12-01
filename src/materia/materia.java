package materia;

import java.util.Stack;

public class materia {
    public static void main(String[] args){

        Stack <Integer> pilha = new Stack <> ();

        // Inserir elementos
        pilha.push(10);
        pilha.push(20);
        pilha.push(30);
        pilha.push(40);

        System.out.println("Pilha: " + pilha);

    }
}
