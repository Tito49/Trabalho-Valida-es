import java.util.Scanner;

public class TesteAcessoMenu {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        Pessoa p = new Pessoa();
        int opcao = 0;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Ver Dados\n2. Mudar Nome\n3. Mudar Ano\n4. Ver Saudação\n5. Sair");
            System.out.print("Escolha: ");
            
            opcao = leitor.nextInt();
            leitor.nextLine(); // Limpa o teclado

            if (opcao == 1) {
                System.out.println(p.toString());
            } else if (opcao == 2) {
                System.out.print("Digite o novo nome: ");
                p.setNome(leitor.nextLine());
            } else if (opcao == 3) {
                System.out.print("Digite o novo ano: ");
                p.setAno(leitor.nextInt());
            } else if (opcao == 4) {
                p.saudacao();
            }

        } while (opcao != 5);

        System.out.println("Fim do programa.");
        leitor.close();
    }
}
