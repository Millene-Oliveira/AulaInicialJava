package ListadeExercícios;

import java.util.Scanner;

public class altura {
	public static void main(String[] args) {
		
		double velocidade, tempo, altura;
		Scanner valor = new Scanner(System.in);
		
		System.out.println("Escreva a velocidade em m/s: ");
		velocidade = valor.nextDouble();
		
		System.out.println("Escreva o tempo em segundos: ");
		tempo = valor.nextDouble();
		
		valor.close();
		
		altura = velocidade*tempo;
		
		System.out.println("A altura percorrida é "+altura+" metros.");
	}
}
