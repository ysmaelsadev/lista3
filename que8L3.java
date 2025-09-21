import java.util.Scanner;

public class que8L3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Digite a base (número natural): ");
        int base = input.nextInt();

        System.out.print("Digite o expoente (número natural): ");
        int expoente = input.nextInt();

        int resultado = 1; 
        for (int i = 1; i <= expoente; i++) {
            resultado = resultado*base;
        }

        System.out.println(  resultado);

        input.close();
    }
}

