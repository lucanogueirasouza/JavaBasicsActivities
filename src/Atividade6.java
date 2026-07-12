public class Atividade6 {
    public static void main(String[] args){
        int ps = 7;
        int tcc = 5;
        int av1 = 10;
        int av2 = 6;

        double mediaFinal = ps * 0.5 + tcc * 0.3 + ((av1 + av2)/2) * 0.2;

        mediaFinal++; // Acrescentando um valor a nota do aluno.

        System.out.println("A média final do aluno foi: " + mediaFinal);
    }
}