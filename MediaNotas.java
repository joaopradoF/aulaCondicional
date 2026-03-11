package aulaCondicional;

import java.util.Scanner;

public class MediaNotas {

	public static void main(String[] args) {
		Scanner ler = new Scanner (System.in);
		double nota1, nota2, nota3, notaFinal, nota4;
		
		System.out.println("Informe a primeira nota: ");
		nota1 = ler.nextDouble();
		
		System.out.println("Informe a segunda nota: ");
		nota2 = ler.nextDouble();
		
		System.out.println("Informe a terceira nota: ");
		nota3 = ler.nextDouble();
		
		System.out.println("Informe a quarta nota: ");
		nota4 = ler.nextDouble();
		
		notaFinal = (nota1 + nota2 + nota3 + nota4) / 4;
		
		if (notaFinal >= 6) {
			System.out.println("Aprovado! Nota final: " + notaFinal);
		} else {
			System.out.println("Reprovado. Nota final: " + notaFinal);
		}
		ler.close();
	}
	
}
