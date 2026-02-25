package ListadeExercícios;
import java.util.Scanner;
public class patrocinio {
	public static void main(String[] args) {
		
		double patrocinio, mat, test, membros, materiais, testes, restante;
		Scanner ler = new Scanner(System.in);
		
		
		System.out.println("Escreva o valor recebido");
		patrocinio = ler.nextDouble();
		
		System.out.println("Escreva qual será a porcentagem do valor utilizada para materiais:");
		mat = ler.nextDouble();
		
		System.out.println("Escreva a porcentagem que será utilizada para testes:");
		test = ler.nextDouble();
		
		System.out.println("Em quantos membros o restante será dividido?");
		membros = ler.nextDouble();
		
		ler.close();
		
		
		materiais = (mat/100)*patrocinio;
		testes = (test/100)*patrocinio;
		restante = (patrocinio-materiais-testes)/membros;
		
		
		System.out.println("Cada membro receberá R$"+restante);
	}
}
