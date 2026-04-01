package Ternario;

import java.util.Scanner;

public class EX1 {
	
	public static void main(String[] args) {
		Scanner ler = new Scanner(System.in);
		int n1, n2, n3, n4, media;
		
		System.out.println("Informe a nota");
		n1 = ler.nextInt();
		System.out.println("Informe a nota");
		n2 = ler.nextInt();
		System.out.println("Informe a nota");
		n3 = ler.nextInt();
		System.out.println("Informe a nota");
		n4 = ler.nextInt();
		
		ler.close();
		
		media = (n1 + n2 + n3 + n4)/4;
		
		System.out.println(media >= 7 ? "Aprovado": "Reprovado");
	}

}
