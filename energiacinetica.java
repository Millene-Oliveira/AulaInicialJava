package ListadeExercícios;

import java.util.Scanner;

public class energiacinetica {
	public static void main(String[] args) {
		double massa, velocidade, energia;
		Scanner ler = new Scanner(System.in);
		
		System.out.println("Escreva a massa do foguete: ");
		massa = ler.nextDouble();
		System.out.println("Escreva a velocidade do foguete: ");
		velocidade = ler.nextDouble();
		ler.close();
		
		energia = (massa*(velocidade*velocidade))/2;
		
		System.out.println("A energia cinética do foguete é de: "+energia+" J.");
	}
}	
