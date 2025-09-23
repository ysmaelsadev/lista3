 import java.util.Scanner;


public class que17L3 {
   

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String nome;
        double largura, comprimento, area, areaTotal = 0;
        char continuar;

        do {
            System.out.print("\nDigite o nome do cômodo: ");
            nome = input.next();

            System.out.print("Digite a largura (m): ");
            largura = input.nextDouble();

            System.out.print("Digite o comprimento (m): ");
            comprimento = input.nextDouble();

            area = largura * comprimento;
            areaTotal += area;

            System.out.printf("Área do cômodo %s = %.2f m²\n", nome, area);

            System.out.print("Deseja adicionar outro cômodo? (S/N): ");
            continuar = input.next().charAt(0);

        } while (continuar == 'S' || continuar == 's');

        System.out.printf("\nÁrea total da residência = %.2f m²\n", areaTotal);
        input.close();
    }
}


