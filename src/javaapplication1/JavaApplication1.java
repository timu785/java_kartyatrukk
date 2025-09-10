package javaapplication1;

public class JavaApplication1 {
    static String[] pakli = new String[21];
    
    public static void main(String[] args) {
        osszeallit();
        kirak();
        
        
    }
    
    private static void osszeallit() {
        String[] szinek = {"P", "T", "Z", "M"};
        String[] ertekek = {"Ász", "Kir", "Fel", "X", "IX", "VIII"};
        
        int k = 0;
        for (int i = 0; i < szinek.length; i++) {
            for (int j = 0; j < ertekek.length; j++) {
                if(k < pakli.length){
                    pakli[k++] = szinek[i] + "_" + ertekek[j];
                }
            }
        }
    }
    
    private static void kirak() {
        for (int i = 1; i < pakli.length; i++) {
            System.out.printf("%-7s".formatted(pakli[i]));
            if(i % 3 == 0){
                System.out.println("");
            }
        }
    }
}
