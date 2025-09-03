package fag;
import java.util.Scanner;
public class Principal {
   public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
      
       for (int i = 1; i <= 3; i++) {
           System.out.println("Insira seu nome:");
           String nome = scanner.nextLine();
           double media = calcularMedia(scanner);
           String resultado = verificarMedia(media);
           exibirResultado(nome, media, resultado);
       }
   }
   public static double calcularMedia(Scanner scanner) {
       System.out.println("Insira suas notas:");
       double nota1 = scanner.nextDouble();
       double nota2 = scanner.nextDouble();
       double nota3 = scanner.nextDouble();
       scanner.nextLine();        
       return (nota1 + nota2 + nota3) / 3;
   }
   public static String verificarMedia(double media) {
       if (media >= 7) {
           return "Aprovado";
       } else {
           return "Reprovado";
       }
   }
   public static void exibirResultado(String nome, double media, String resultado) {
       System.out.println("Aluno: " + nome + " | Média: " + media + " | Resultado: " + resultado);
   }
}
