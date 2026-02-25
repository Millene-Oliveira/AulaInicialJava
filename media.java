package ListadeExercícios;

import java.util.Scanner;

public class media {
	public static void main(String[] args) {
		double l1, l2, l3, l4, l5;
		
		Scanner ler = new Scanner(System.in);
		
		System.out.println("Escreva o resultado do primeiro lançamento:");
		l1 = ler.nextDouble();
		System.out.println("Escreva o resultado do segundo lançamento:");
		l2 = ler.nextDouble();
		System.out.println("Escreva o resultado do terceiro lançamento:");
		l3 = ler.nextDouble();
		System.out.println("Escreva o resultado do quarto lançamento:");
		l4 = ler.nextDouble();
		System.out.println("Escreva o resultado do quinto lançamento:");
		l5 = ler.nextDouble();
		ler.close();
		
		System.out.println("A média desses lançamentos é "+((l1+l2+l3+l4+l5)/5)+"m.");
	}
}
