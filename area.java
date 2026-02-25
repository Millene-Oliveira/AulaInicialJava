package ListadeExercícios;
import java.util.Scanner;
public class area {
	public static void main(String[] args) {
		double raio, area;
		Scanner ler = new Scanner(System.in);
		
		System.out.println("Escreva o raio da base do foguete: ");
		raio = ler.nextDouble();
		ler.close();
		
		area = (3.14*(raio*raio));
		
		System.out.println("A área da base do foguete é de "+area+" m².");
	}
}
