public class LacoWhile {
    public static void main(String[] args) {
        int i = 0; // declaro a variável "i" como 0 para começar a contagem de 0.
        while (i <= 100){ // enquando a variável "i" for menor ou igual a 100, o while continua por ser True.
            System.out.println(i); // imprimo cada número no console.
            i++; // adiciono +1 em "i" para que não imprima sempre o mesmo valor e fique em um loop infinito.
        }
    }
}