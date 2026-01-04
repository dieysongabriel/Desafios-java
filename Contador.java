



public class Contador {
    public static void p(Object msg) {
        System.out.println(msg);
    }

    public void contar(String frase) {
        String fraseSeparada[] = frase.split(" ");
        
        p(fraseSeparada.length);
    }


}