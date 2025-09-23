
 import java.util.Scanner;
public class que18L3 {
   


    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num, maior = 0, menor = 0;
        boolean primeiro = true;

        System.out.println("Digite números positivos (negativo para encerrar):");

        while (true) {
            num = input.nextInt();

            if (num < 0) break;

            if (primeiro) {
                maior = menor = num;
                primeiro = false;
            } else {
                if (num > maior) maior = num;
                if (num < menor) menor = num;
            }
        }

        if (!primeiro) {
            System.out.println("Maior valor = " + maior);
            System.out.println("Menor valor = " + menor);
        } else {
            System.out.println("Nenhum valor positivo informado.");
        }

        input.close();
    }
}


