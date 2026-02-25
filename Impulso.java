package ListadeExercícios;

import java.util.Scanner;

public class impulso {
	public static void main(String[] args) {
		double forca, tempo, impulso;
		Scanner ler = new Scanner(System.in);
		
	System.out.println("Escreva a força em Newtons: ");
	forca = ler.nextDouble();
	
	System.out.println("Escreva o tempo em segundos: ");
	tempo = ler.nextDouble();
	
	impulso = forca*tempo;
	ler.close();
	
	System.out.println("O valor do impulso total é: "+impulso+" newton-segundos.");
	}
}
