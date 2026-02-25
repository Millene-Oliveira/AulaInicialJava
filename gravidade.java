package ListadeExercícios;
import java.util.Scanner;
public class gravidade {
	public static void main(String[] args) {
		
		double altura, velocidade, tempo, gravidade;
		Scanner ler = new Scanner(System.in);
		
		
		System.out.println("Determine a velocidade: ");
		velocidade = ler.nextDouble();
		
		System.out.println("Determine o tempo: ");
		tempo = ler.nextDouble();
		
		System.out.println("Determine a gravidade do local (se for um lançamento, considere a gravidade negativa):");
		gravidade = ler.nextDouble();
		
		ler.close();
		
		
		altura = (velocidade*tempo)-(gravidade*(tempo*tempo)/2);
		
		
		System.out.println("A altura percorrida durante a queda/lançamento foi "+altura);
	}
}
