public class Atividade11{
    public static void main(String[] args){
        boolean verFal = !true;

        if (verFal)
            System.out.println("VERDADEIRO"); // pode-se - quando há apenas uma linha de codigo após o if ou else, escrever a condição sem as chaves.
        else {
            System.out.println("FALSO!");
            System.out.println("Esse bloco acontece quando a variável é falsa."); // quando há mais de uma linha na condição, é preciso usar chaves.
        }
    }
}