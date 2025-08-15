package View;

import java.util.Scanner;

import Controller.RecursividadeController;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		RecursividadeController rc = new RecursividadeController();
		
		Scanner sc = new Scanner(System.in);
		
		int num;
		
		do {
			
			System.out.println("Escreva um número para calcular Fatorial: (limitado a 11)");
			num = sc.nextInt();
			
		} while (num >= 12);
		
		sc.close();
		
		int fatorial = rc.fatorial(num);
		
		System.out.println(fatorial);
		
	}

}
