import java.util.Scanner;

public class LacoFor{
    public static void main(String[] args){
        Scanner leitor = new Scanner(System.in);

        System.out.print("Digite a quantidade de alunos: ");
        int qtdAlunos = leitor.nextInt();

        double somaNotas = 0;

        for (int contador = 0; contador < qtdAlunos; contador++){
            System.out.print("Digite a nota do " + (contador + 1) + "° aluno: ");
            float nota = leitor.nextFloat();

            if (nota < 0 || nota > 10) {
                System.out.println("Nota inválida!");
                contador--;
            } else {
                somaNotas += nota;
            }
        }

        double media = somaNotas/qtdAlunos;

        System.out.println("A média de notas dos alunos, é: " + media);
    }
}