public class Palindromo {
    
    public static void p(Object msg) {
        System.out.println(msg);
    }

    public void verificar(String palavra){
        String palavraInvertida = new StringBuilder(palavra).reverse().toString();

        if(palavra.equals(palavraInvertida)) {
            System.out.printf("A palavra %s é palindromo", palavra);
        } else {
            p("Não é palindromo");
        }
    }
}
