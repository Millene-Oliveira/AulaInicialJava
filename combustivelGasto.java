package ListadeExercícios;

import java.util.Scanner;

public class combustivelGasto {
	public static void main(String[] args) {
		double capacidade, consumo, tempo;
		Scanner ler = new Scanner(System.in);
		
		System.out.println("Qual é a capacidade do tanque do foguete?");
		capacidade = ler.nextDouble();
		System.out.println("Qual é a consumo por segundo do tanque do foguete?");
		consumo = ler.nextDouble();
		ler.close();
		
		tempo = capacidade/consumo;
		
		System.out.println("O tanque dura "+tempo+" segundos.");
	}
}
