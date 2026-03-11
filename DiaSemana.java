package aulaCondicional;

import java.util.Scanner;

public class DiaSemana {

	public static void main(String[] args) {
		Scanner ler = new Scanner (System.in);
		int resposta;
		
		System.out.println("Digite o número do dia da semana (1-7): ");
		resposta = ler.nextInt();
		
		if (resposta == 1) {
			System.out.println("Domingo");
		} else if (resposta == 2) {
			System.out.println("Segunda-feira");
		} else if (resposta == 3) {
			System.out.println("Terça-feira");
		} else if (resposta == 4) {
			System.out.println("Quarta-feira");
		} else if (resposta == 5) {
			System.out.println("Quinta-feira");
		} else if (resposta == 6) {
			System.out.println("Sexta-feira");
		} else if (resposta == 7) {
			System.out.println("Sábado");
		} else {
			System.out.println("Não existe esse dia na semana");
		}
		ler.close();
	}

}
