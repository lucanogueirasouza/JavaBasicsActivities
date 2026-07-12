package AtividadePOO1Classe;

import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner modeloPessoaMac = new Scanner(System.in);

        Computador macbook = new Computador();

        System.out.print("Qual é o modelo do seu MacBook? ");
        macbook.modelo = modeloPessoaMac.nextLine();

        System.out.print("Quando de memória RAM tem o seu MacBook? ");
        macbook.memoriaRam = modeloPessoaMac.nextInt();
        modeloPessoaMac.nextLine();

        System.out.print("Qual o processador do seu MacBook? ");
        macbook.processador = modeloPessoaMac.nextLine();

        System.out.println("Modelo do seu Mac: " + macbook.modelo + System.lineSeparator()
        + "Qtd. de memória RAM do seu Mac: " + macbook.memoriaRam + System.lineSeparator()
        + "Processador do seu Mac: " + macbook.processador + System.lineSeparator());

        /*

        Trabalhando com classes, devemos entender que as classes são basicamente
        oq aquele produto final que queremos tem em comum (utilizamos classe principalmente
        quando queremos fazer varias copias de diversos produtos finais que tem atributos em
        comum, por exemplo: PC´s, todos eles tem processador, modelo, memoria ram, etc.
        Então criamos uma classe com o nome do produto que queremos, designamos os atributos
        que ele terá e, criamos um novo objeto que terá esses atributos, exemplo:

        nomeDaClasse nomeDoObjeto = new nomeDaClasse();
        Computador macbook = new Computador();
         */
    }
}