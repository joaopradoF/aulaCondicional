package aulaCondicional;

import java.util.Scanner;

public class Contas {

	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int numero1, calculo, numero2, resultado;
		
		System.out.println("Digite o primeiro valor a ser calculado: ");
		numero1 = ler.nextInt();
		
		System.out.println("Que tipo de operação você deseja fazer?");
		System.out.println("(1: soma) (2: subtração) (3: divisão) (4: Multiplicação)");
		calculo = ler.nextInt();
		
		System.out.println("Digite o último valor a ser calculado: ");
		numero2 = ler.nextInt();
		
		if (calculo == 1) {
			resultado = numero1 + numero2;
			System.out.println("Resultado: " + resultado);
		} else if (calculo == 2) {
			resultado = numero1 - numero2;
			System.out.println("Resultado: " + resultado);
		} else if (calculo == 3) {
			resultado = numero1 / numero2;
			System.out.println("Resultado: " + resultado);
		} else if (calculo == 4) {
			resultado = numero1 * numero2;
			System.out.println("Resultado: " + resultado);
		} else {
			System.out.println("Sinal inválido");
		}

		ler.close();
	}
}