package view;
import controller.ConverteController;
import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		
		ConverteController converteController = new ConverteController();
		Scanner sc = new Scanner (System.in);
		int n = 0;
		
		System.out.println("---------CONVERSÃO PARA BINÁRIO-----------");
		System.out.print("Digite um número positivo <= 1000: ");
		n = sc.nextInt();
			
		while (n <= 0 || n > 1000) {
			System.out.print("Deve ser um número positivo <= 1000: ");
			n = sc.nextInt();
		} 
		
		System.out.println("Convertendo...");
		
		String result = converteController.decToBin(n);
		System.out.println("Resultado: " + result);
	}
}
