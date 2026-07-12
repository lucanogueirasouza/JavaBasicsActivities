package AtividadePOO2RelClasse;

public class Main {
    public static void main(String[] args){
        Computador notebook = new Computador();

        notebook.modelo = "Dell G15";
        notebook.valor = 5300;

        Fabricante fabricanteDell = new Fabricante();

        fabricanteDell.nome = "Dell Computadores";
        fabricanteDell.endereco = "Av. Paulista 459, Torre F";

        notebook.fabricante = fabricanteDell;

        System.out.println("Modelo do Notebook: " + notebook.modelo + System.lineSeparator()
        + "Valor do Notebook: " + notebook.valor + System.lineSeparator()
        + "Fabricante do Notebook: " + fabricanteDell.nome + System.lineSeparator()
        + "Endereço do fabricante: " + fabricanteDell.endereco);
    }
}
