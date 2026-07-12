import java.util.Scanner;

public class SwitchCase {
     public static void main(String[] args){
         Scanner option = new Scanner(System.in);

         System.out.print("What you want?" + System.lineSeparator()
         + "1) Cake" + System.lineSeparator()
         + "2) Sandwich" + System.lineSeparator()
         + ">>> ");

         int number = option.nextInt();

         switch (number){
             case 1:
                 System.out.println("You chose the cake, take it!");
                 break;
             case 2:
                 System.out.println("You chose the sandwich, take it!");
                 break;
             default:
                 System.out.println("Choose a validate option!");
         }

     }
}