package fag;

import java.util.Scanner;

public class Banco {

	public static void main(String[] args) {
	Scanner scanner = new Scanner(System.in);
	double[] notas = new double[5];
	for(int i=0; i<=4; i++) {
		System.out.println("entre com a sua nota"+(i +1)+":");
		notas[i]=scanner.nextDouble();
		
	}
	double soma=0;
	int acimaDaMedia = 0;
	for(double nota:notas) {
		soma +=nota;
		if (nota > 7) {
            acimaDaMedia++;
        }
	}
	double media=soma/notas.length;
	double maior=0;
	double menor=0;
	 for (double nota : notas) {
         if (nota > maior) maior = nota;
         if (nota < menor) menor = nota;
     }
	 for(int i=0; i<=4; i++) {
		 System.out.println("Notas"+notas[i]);
	 }
	System.out.println("Sua media e"+media);
    System.out.println("Maior nota: " + maior);
    System.out.println("Menor nota: " + menor);
    System.out.println("Notas acima da media: " + acimaDaMedia);
	
	
	}
}