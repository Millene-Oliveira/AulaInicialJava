package ListadeExercícios;

import java.util.Scanner;

public class combustivel {
		public static void main(String[] args) {
			
			double consumo, tempo, gasto;
			Scanner ler = new Scanner(System.in);
			
			System.out.println("Escreva quantos kg de combustível é gasto por segundo: ");
			consumo = ler.nextDouble();
			
			System.out.println("Escreva por quantos segundos o carro ficou ligado: ");
			tempo = ler.nextDouble();
			
			gasto = consumo*tempo;
			ler.close();
			
			System.out.println("O consumo de combustível foi :"+gasto+" kg.");
	}
}
