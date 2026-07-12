package AtividadePOO3Metodo;

public class Computador {
    String modelo;
    int memoriaRam;
    int valor;
    Fabricante fabricante;

    // Métodos -> são como funções - blocos de códigos reutilizáveis.
    public double calcularDesconto (double desconto) {
        return valor - (valor * desconto);
    }

    public boolean adicionarMemoriaRam (int quantidade) {
        if (quantidade % 2 == 0) {
            memoriaRam += quantidade;
            valor += quantidade * 150;
            return true;
        } else {
            return false;
        }
    }
}




