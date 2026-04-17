package entradaSaida;

import java.util.Scanner;

public class aulaOperadores {

	public static void main(String[] args) {
		
		float celsius, fahrenheit;
		Scanner leia = new Scanner(System.in);

		System.out.println("Insira a temperatuda em Celsius: ");
		celsius = leia.nextFloat();
		
		fahrenheit = celsius * 1.8f + 32;
		
		System.out.println("A Temperatura em Fahrenheit é: " + fahrenheit);
		
		

	}

}
