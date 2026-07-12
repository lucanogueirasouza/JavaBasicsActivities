public class Atividade8{
    public static void main(String[] args){
        int contaBancaria = 500;
        int valorSaque = 700;

        if (valorSaque <= contaBancaria) {
            contaBancaria -= valorSaque;

            System.out.println("O valor R$" + valorSaque + " foi sacado da conta");
    } else {
            System.out.println("O valor de saque é superior ao valor disponivel na conta.");
        }
    }
}