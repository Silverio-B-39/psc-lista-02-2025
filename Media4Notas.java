package Exe3;

import java.util.Scanner;

public class Media4Notas {

	public static void main(String[] args) {
		int numero1;
		int numero2;
		int numero3;
		int numero4;

		Scanner scanner = new Scanner(System.in);

		System.out.println("Digite o primeiro número: ");
		numero1 = scanner.nextInt();

		System.out.println("Digite o segundo número: ");
		numero2 = scanner.nextInt();

		System.out.println("Digite o terceiro número:");
		numero3 = scanner.nextInt();

		System.out.println("Digite o quarto número: ");
		numero4 = scanner.nextInt();
		int media = (numero1 + numero2 + numero3 + numero4) / 4;

		System.out.println("A média das 4 notas é: " + media);

		scanner.close();
	}

}
