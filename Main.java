
import java.util.ArrayList;
import java.util.Scanner;

class Produto {
    String nome;
    double preco;
    int quantidade;

    Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = quantidade;
    }
 
}

public class Main {
    public static void  main(String[] args) {
    Scanner scan = new Scanner(System.in);

    ArrayList<Produto> produtos = new ArrayList<>();
    String opcao;

    do {
        System.out.print("Nome do produto: ");
        String nome = scan.nextLine();


        System.out.print("Preço do produto");
        double preco = scan.nextDouble();

        System.out.print("Quantidade do produto: ");
        int quantidade = scan.nextInt();
        scan.nextLine();

        produtos.add(new Produto(nome, preco, quantidade));

        System.out.print("Quer continuar comprando? ");
        opcao = scan.nextLine();

    } while (opcao.equalsIgnoreCase("s"));

    double total = 0;
    for(Produto p : produtos) {
        total += p.preco * p.quantidade;
    }

    if (total >= 100) {
            double desconto = total * 0.10;
            double totalComDesconto = total - desconto;
            System.out.println("Total com desconto: R$ " + totalComDesconto);
        } else {
            System.out.println("Total da compra: R$ " + total);
        }

    
}
}
