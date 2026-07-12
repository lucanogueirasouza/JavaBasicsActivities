import java.util.Scanner;

public class ProjetoCalculadora{
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);

        System.out.println("----- CALCULADORA EM JAVA -----");

        System.out.print("1) Soma" + System.lineSeparator() +
        "2) Subtração" + System.lineSeparator() +
        "3) Divisão" + System.lineSeparator() +
        "4) Potenciação" + System.lineSeparator() +
                ">>> ");
        int escolha = entrada.nextInt();

        if (escolha == 1) {
            System.out.print("Digite o 1° número: ");
            float num1 = entrada.nextFloat();

            System.out.print("Digite o 2° número: ");
            float num2 = entrada.nextFloat();

            float soma = num1 + num2;

            System.out.println("A soma, é: " + soma);
        } else if (escolha == 2) {
            System.out.print("Digite o 1° número: ");
            float num1 = entrada.nextFloat();

            System.out.print("Digite o 2° número: ");
            float num2 = entrada.nextFloat();

            float sub = num1 - num2;

            System.out.println("A subtração, é: " + sub);

        } else if (escolha == 3) {
            System.out.print("Digite o 1° número: ");
            float num1 = entrada.nextFloat();

            System.out.print("Digite o 2° número: ");
            float num2 = entrada.nextFloat();

            if (num1 == 0 || num2 == 0) {
                System.out.println("NÃO EXISTE DIVISÃO POR 0!!");
            } else {
                float div = num1 / num2;

                System.out.println("A divisão, é:" + div);
            }
        } else {
            System.out.print("Digite o 1° número: ");
            double num1 = entrada.nextDouble();

            System.out.print("Digite o 2° número: ");
            double num2 = entrada.nextDouble();

            double pot = Math.pow(num1, num2);

            System.out.println("A potenciação, é: " + pot);
        }
    }
}