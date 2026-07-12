public class Atividade7{
    public static void main(String[] args){
        int media = 7;
        int presenca = 30;

        boolean passouAno = media > 6 && presenca >= 75; // Comparador E

        if (passouAno) {
            System.out.println("Passou de ano");
        } else {
            System.out.println("Não passou de ano");
        }
    }

    public static void comparadorOu(String[] args){ // Comparador OU
        int media = 7;
        int presenca = 30;

        if (presenca > 90 || media >= 9) {
            System.out.println("Passou de ano");
        } else {
            System.out.println("Não passou de ano");
        }
    }


}