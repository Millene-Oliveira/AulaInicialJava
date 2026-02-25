package ListadeExercícios;

import java.util.Scanner;

public class massa {
	public static void main(String[] args) {
		double estrutura, combustivel, carga, massa;
		Scanner ler = new Scanner(System.in);
		
		System.out.println("Escreva quantos kg de estrutura o foguete possui: ");
		estrutura = ler.nextDouble();
		
		System.out.println("Escreva quantos kg de combustível o foguete possui: ");
		combustivel = ler.nextDouble();
		
		System.out.println("Escreva quantos kg de carga útil o foguete possui: ");
		carga = ler.nextDouble();
		
		ler.close();
		
		massa= estrutura+combustivel+carga;
		
		System.out.println("A massa total do foguete é: "+(massa)+" kg.");
		

	}
}
