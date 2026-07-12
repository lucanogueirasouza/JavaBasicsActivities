package AtividadePOO3Metodo;

import AtividadePOO3Metodo.Fabricante;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Computador notebook = new Computador();

        notebook.modelo = "Macbook M1";
        notebook.valor = 6000;
        notebook.memoriaRam = 8;

        Fabricante fabricante = new Fabricante();

        fabricante.nome = "Apple";
        fabricante.endereco = "Faria Lima, 492. Bloco C, 17° Andar.";

        notebook.fabricante = fabricante;

        Scanner entrada = new Scanner(System.in);

        System.out.print("Quer adicionar quanto de memória RAM? ");
        int adcMM = entrada.nextInt();
        notebook.adicionarMemoriaRam(adcMM);

        System.out.println("Valor total do MacBook: " + notebook.valor + System.lineSeparator()
                + "Valor com desconto de 10%: " + notebook.calcularDesconto(0.1));

    }
}

