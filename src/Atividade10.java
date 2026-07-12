public class Atividade10{
    public static void main(String[] args){
        byte num = 127;

        if (num > 127 || num < -128) {
            System.out.println("Esse número NÂO pode ser do tipo byte."); // Utilizamos como metáfora pois essa condição nunca se concretizará - a IDE irá postular o erro antes.
        } else {
            System.out.println("Esse número PODE ser do tipo byte.");
        }
    }
}