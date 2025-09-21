import java.util.Scanner;

public class que2L3 {
    public static void main(String[] args) {
        Scanner input  = new Scanner(System.in);
        System.out.println("Insira o número da tabuada que você deseja >> ");
        int numero = input.nextInt();

        for (int i = 0; i <= 10; i++) {  
            int tabuada = numero * i;
            System.out.println( tabuada);
        }

        input.close();
    }
}
