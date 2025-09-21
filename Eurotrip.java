package Exe5;

import java.util.Scanner;

public class Eurotrip {

	public static void main(String[] args) {
		int valoralemanha;
		int valorportugal;
		int valoritalia;
		int numerodepessoas;

		Scanner scanner = new Scanner(System.in);

		System.out.println("Digite o valor valor atualizado da passagem para Alemanhã: ");
		valoralemanha = scanner.nextInt();

		System.out.println("Digite o valor valor atualizado da passagem para Portugal: ");
		valorportugal = scanner.nextInt();

		System.out.println("Digite o valor valor atualizado da passagem para Italia: ");
		valoritalia = scanner.nextInt();

		System.out.println("Digite o número de pessoas desta viagem: ");
		numerodepessoas = scanner.nextInt();

		int valortotal = (valoralemanha + valorportugal + valoritalia) * numerodepessoas;

		System.out.println("O valor total desta viagem é de : " + valortotal);

		scanner.close();

	}

}
