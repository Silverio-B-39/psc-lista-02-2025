package Exe4;

import java.util.Scanner;

public class PrecoGasolina {

	public static void main(String[] args) {
		float valorlitrogasolina;
		float quantidadelitros;

		Scanner scanner = new Scanner(System.in);

		System.out.println("Digite o valor do litro da gasolina: ");
		valorlitrogasolina = scanner.nextFloat();

		System.out.println("Digite a quantidade em litros: ");
		quantidadelitros = scanner.nextFloat();

		float valorfinal = valorlitrogasolina * quantidadelitros;

		System.out.println("Você deverá pagar o valor de : " + valorfinal);

		scanner.close();

	}

}
