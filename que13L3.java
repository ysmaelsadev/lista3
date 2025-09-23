import java.util.Scanner;
public class que13L3 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        float num;
        float soma=0;
        float media;

        for (float i=1; i<=10; i++) {
            System.out.println("diga o " + i + " numero para somar e encontrar a média entre eles");
            num= input.nextFloat();
            soma=soma+num;
            

            

        } media= soma/10;
        System.out.println("a soma dos 10 numeros inseridos são: "+ soma+ "e a média é>>"+ media);
        input.close();
    }
    
}
