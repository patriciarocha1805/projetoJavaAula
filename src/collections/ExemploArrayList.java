package collections;

import java.util.ArrayList;

public class ExemploArrayList {

	public static void main(String[] args) {
		// Cria a Collection ArrayList, do tipo Double, chamada notas
				ArrayList<Double> notas = new ArrayList<Double>();
				
				notas.add(7.0);
				notas.add(5.0);
				notas.add(4.0);
				notas.add(10.0);
				notas.add(4.0);
				
				System.out.println("\nNotas cadastradas: " + notas);

				// Checa se a lista está vazia
				System.out.println("\nA lista está vazia? " + notas.isEmpty());

				// Exibe o tamanho da lista (numero de elementos)
				System.out.println("\nO tamanho da lista é: " + notas.size());
				
				// Limpa a lista e mostra que ela está vazia
				notas.clear();
				System.out.println("\nA lista está vazia: " + notas);

	}

}
