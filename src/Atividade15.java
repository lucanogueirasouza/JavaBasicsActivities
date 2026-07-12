import java.util.Scanner;

public class Atividade15{
    public static void main(String[] args){
        Scanner escolha = new Scanner(System.in);

        System.out.print("Quantas laranjas você deseja comprar? ");
        int qtdLaranjas = escolha.nextInt();

        System.out.print("O pagamento será pix? (S/N)" + System.lineSeparator() + ">>> ");
        String pagamento = escolha.next();

        if (qtdLaranjas < 10) {
            var vlrLaranja = qtdLaranjas * 2.5;

            if (pagamento.equals("S")) {
                double vlrFinal = vlrLaranja * 0.9;
                System.out.println("O valor final com desconto no PIX, é: " + vlrFinal);
            } else {
                System.out.println("O valor final SEM desconto do PIX, é: " + vlrLaranja);
            }
        } else {
            var vlrLaranja = qtdLaranjas * 2;

            if (pagamento.equals("S")) {
                double vlrFinal = vlrLaranja * 0.9;
                System.out.println("O valor final com desconto no PIX, é: " + vlrFinal);
            } else {
                System.out.println("O valor final SEM desconto do PIX, é: " + vlrLaranja);
            }
        }
    }
}