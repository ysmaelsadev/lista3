public class que11L3 {
    
    public static void main(String[] args) {
        long total = 0;       
        long grãos = 1;       

        for (int i = 1; i <= 64; i++) {
            total += grãos;       
            grãos *= 2;        
        }

        System.out.println("O somatório total de grãos no tabuleiro é: " + total);
    }
}

    

