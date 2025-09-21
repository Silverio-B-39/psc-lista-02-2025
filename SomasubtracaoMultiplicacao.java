package Exe2;

import java.util.Scanner;

public class SomasubtracaoMultiplicacao {

	public static void main(String[] args) {
		int numero1;
		int numero2;

		Scanner scanner = new Scanner(System.in);

		System.out.println("Digite o primeiro número: ");
		numero1 = scanner.nextInt();

		System.out.println("Digite o segundo número: ");
		numero2 = scanner.nextInt();

		int soma = numero1 + numero2;
		int subtracao = numero1 - numero2;
		int multiplicacao = numero1 * numero2;

		System.out.println("O resultado da soma é!: " + soma);
		System.out.println("O resultado da subtração é!: " + subtracao);
		System.out.println("O resultado da  multiplicação é!: " + multiplicacao);

		scanner.close();

	}

}
