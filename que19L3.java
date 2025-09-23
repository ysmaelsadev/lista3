import java.util.Scanner;
public class que19L3 {
    


    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int dividendo, divisor, quociente = 0;

        System.out.print("Digite o dividendo: ");
        dividendo = input.nextInt();

        System.out.print("Digite o divisor: ");
        divisor = input.nextInt();

        if (divisor == 0) {
            System.out.println("Erro: divisão por zero!");
            input.close();
            return;
        }

        while (dividendo >= divisor) {
            dividendo -= divisor;
            quociente++;
        }

        System.out.println("Quociente = " + quociente);

        input.close();
    }
}

