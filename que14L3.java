import java.util.Scanner;

public class que14L3 {
    

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double soma = 0;       
        int count = 0;        

        while (true) {
            System.out.print("Digite um valor (negativo para sair): ");
            double valor = input.nextDouble();

            if (valor < 0) { 
                break;
            }

            soma += valor;     
            count++;           
        }

        if (count > 0) {
            double media = soma / count;
            System.out.println("Total de valores lidos: " + count);
            System.out.println("Soma: " + soma);
            System.out.println("Média: " + media);
        } else {
            System.out.println("Nenhum valor positivo foi inserido   ");
        }

        input.close();
    }
}

