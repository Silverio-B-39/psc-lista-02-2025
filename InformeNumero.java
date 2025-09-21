package Exe1;

import java.util.Scanner;

public class InformeNumero {

	public static void main(String[] args) {
		String numero;
		Scanner scanner = new Scanner(System.in);

		System.out.println("Digite um número: ");
		numero = scanner.nextLine();

		System.out.println("O número informado foi!: " + numero);
		scanner.close();
	}

}
