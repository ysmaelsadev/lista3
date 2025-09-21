public class que7L3 {
    public static void main(String[] args) {
     
        int base = 3;
        long resultado = 1;

        for (int expoente = 0; expoente <= 15; expoente++) {
            System.out.println("3 elevado" + expoente + " = " + resultado);
            resultado *= base;
        }
    }
}

