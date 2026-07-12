public class Atividade12 {
    public static void main(String[] args){
        int ps = 3;
        int tcc = 4;
        int av1 = 10;
        int av2 = 6;

        double mediaFinal = ps * 0.5 + tcc * 0.3 + ((av1 + av2)/2) * 0.2;

        mediaFinal++; // Acrescentando um valor a nota do aluno.

        System.out.println("A média final do aluno, é: " + mediaFinal);

        if (mediaFinal >= 7){
            System.out.println("Passou de ano! Parabéns.");
    } else if (mediaFinal >= 5) {
            System.out.println("Precisa fazer a prova final para passar.");
        } else {
            System.out.println("Reprovado.");
        }
    }
}