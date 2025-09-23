import java.util.Scanner;

public class que12L3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double somatorio = 0;  

        for (int i = 1; i <= 15; i++) {
            System.out.print("Digite o " + i + " número inteiro: ");
            int numero = input.nextInt();
            double fatorial = 1;

          
            for (int y = 1; y <= numero; y++) {
                fatorial *= y;
            }

            somatorio += fatorial;  
        }

        System.out.println("O somatório dos fatoriais é: " + somatorio);
        input.close();
    }
}
