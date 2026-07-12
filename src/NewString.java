public class NewString {
    public static void main(String[] args){
        String nome = "Luca";

        String nome2 = new String("Luca");

        if (nome == nome2) {
            System.out.println("Iguais.");
        } else {
            System.out.println("Diferentes.");
        }

        
        if (nome.equals(nome2)) {
            System.out.println("Iguais.");
        } else {
            System.out.println("Diferentes.");
        }
    }
}