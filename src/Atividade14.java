import java.util.Scanner;

public class Atividade14{
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);

        System.out.println("-=-=-=- CALCULADORA DE SOMA -=-=-=-");

        System.out.print("Digite o 1° número: ");
        int num1 = entrada.nextInt();

        System.out.print("Digite o 2° número: ");
        int num2 = entrada.nextInt();

        int soma = num1 + num2;

        System.out.println("A soma dos números, é: " + soma);
    }
}