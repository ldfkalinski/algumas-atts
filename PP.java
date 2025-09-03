package fag;
import java.util.Scanner;
import java.text.NumberFormat;
import java.util.Locale;
public class PP {
        
        static double saldo = 0;
        static final double limiteDiario = 500;
   static final Locale LOCALE_BR = new Locale("pt", "BR");
   static final NumberFormat BRL = NumberFormat.getCurrencyInstance(LOCALE_BR);
        public static void main(String[] args) {
Scanner scanner = new Scanner (System.in);
if (senhaUsuario(scanner)) {
    System.out.println("Bem-vindo");
} else {
    System.out.println("Senha incorreta!");
    return;
}
int opcao = 0;
while (opcao!=4) {
         System.out.println("1.Consultar saldo");
         System.out.println("2.Depositar dinheiro");
         System.out.println ("3.Sacar dinheiro");
         System.out.println("4.Sair");
         System.out.println ("Digite:");
         opcao = scanner.nextInt();        
        
         if (opcao == 1) {
                 consultarSaldo(saldo);
                         
                  }
                  else if (opcao == 2) {
                 depositarDinheiro(scanner);
                  }
                  else if (opcao == 3) {
                 sacarDinheiro(scanner);
                  }
                  else if (opcao == 4) {
                          System.out.println("Saindo");
                  }
                  else {
                          System.out.println("Digite opcao valida");
                  }
}
scanner.close();
        }
public static void consultarSaldo (double saldo) {
System.out.println("Saldo: " + BRL.format(saldo));
        
        
}
public static void depositarDinheiro (Scanner scanner) {
        System.out.println("Digite o valor que deseja depositar:");
        double deposito = scanner.nextDouble();
        
        if (deposito <= 0) {
                System.out.println("Digite um valor valido");
                
        }else {
        saldo+=deposito;
   System.out.println("Você depositou " + BRL.format(deposito));
        }
        
}
        
public static void sacarDinheiro (Scanner scanner) {
        
        System.out.println("Digite o valor que deseja sacar:");
        double sacar = scanner.nextDouble();
        
        if (sacar <=0) {
                System.out.println("Digite um valor valido!");
                
                }
        else if (sacar > saldo) {
                System.out.println("Saldo insuficiente");
        }
        else if (sacar>=limiteDiario) {
                 System.out.println("Valor excede o limite diário de " + BRL.format(limiteDiario));
        }
        
        else {
                        saldo-=sacar;
                        System.out.println("Saque concluido!");
                        System.out.println("Você sacou " + BRL.format(sacar));
                        
                }
        
        
        
}
public static boolean senhaUsuario (Scanner scanner) {
        String senhaCorreta = "123";
        int tentativa = 3;
 
 while(tentativa >0) {
          System.out.println("Digite sua senha:");
          String senhaUsuario = scanner.next();
         
 if(senhaUsuario.equals(senhaCorreta)) {
          return true;
         
 }else {
        tentativa--;
        System.out.println("Senha incorreta!");
   System.out.println("Tentativas restantes: " + tentativa);
 }
  }
 return false;
}
        
}
