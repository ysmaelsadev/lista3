import java.util.Scanner;

public class que1L3 {
    public static void main(String[] args) {
        Scanner input  = new Scanner(System.in);

        for (int i = 15;  i <=100; i++){
            int quadrado= i*i;
            System.out.println(quadrado);
        }
        input.close();
    }
}