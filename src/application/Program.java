package application;

import java.util.Scanner;

public class Program {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		CaesarCipher cipher = new CaesarCipher();

		System.out.print("Cifrar ou Decifrar? [C/D]: ");
		char option = sc.next().charAt(0);

		if (option == 'C') {
			
			sc.nextLine();
			System.out.print("Digite um texto para cifrar: ");
			String texto = sc.nextLine();

			System.out.print("Digite um offset: ");
			int offset = sc.nextInt();

			String cipheredMessage = cipher.cipher(texto, offset);

			System.out.println(cipheredMessage);
		}

		if (option == 'D') {
			
			sc.nextLine();
			System.out.print("Digite uma palavra para decifrar: ");
			String texto = sc.nextLine();

			System.out.print("Digite o offset: ");
			int offset = sc.nextInt();

			String decipheredSentence = cipher.decipher(texto, offset);

			System.out.println(decipheredSentence);
		}
		else {
			System.out.println("Opção inválida!");
		}

//		String decipheredSentence = cipher.decipher("ro dyvn wo s myevn xofob dokmr k vvkwk dy nbsfo", 36);
//		System.out.println(decipheredSentence);

		sc.close();
	}

}
