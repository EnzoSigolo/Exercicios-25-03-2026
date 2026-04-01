package Ternario;

import java.util.Scanner;

public class EX2 {
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		
		int v1;
		
		System.out.println("Informe o valor");
		v1 = ler.nextInt();
		
		ler.close();
		
		System.out.println(v1 % 5 == 0 ? "O numero " + v1 + " é multiplo de 5" : "O numero " + v1 + " não é multiplo de 5");
	}

}
