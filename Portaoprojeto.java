import java.util.Scanner;

public class Portaoprojeto {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("=== SISTEMA DE ABERTURA DE PORTÃO ===");
        System.out.print("Crie a senha principal 1: ");
        String senha1 = sc.nextLine();

        System.out.print("Crie a senha principal 2: ");
        String senha2 = sc.nextLine();

        System.out.print("Crie a senha extra: ");
        String senhaExtra = sc.nextLine();

        System.out.println("\nSenhas criadas com sucesso!");
        System.out.println("-------------------------------------");

        
        System.out.print("\nDigite a senha principal 1: ");
        String s1 = sc.nextLine();

        System.out.print("Digite a senha principal 2: ");
        String s2 = sc.nextLine();

        System.out.print("Digite a senha extra: ");
        String s3 = sc.nextLine();

        boolean p = s1.equals(senha1);
        boolean q = s2.equals(senha2);
        boolean r = s3.equals(senhaExtra);

        boolean acesso = (p && q) || r;

        // Resultado
        if (acesso) {
            System.out.println("\n✅ ACESSO CONCEDIDO! Portão abrindo...");
            System.out.println("[=========]");
            System.out.println("[ ====    ]");
            System.out.println("[   ==    ]");
            System.out.println("[         ]");
            System.out.println("[  ABERTO  ]");
        } else {
            System.out.println("\n❌ ACESSO NEGADO! Portão permanece fechado.");
            System.out.println("[=========]");
        }

        sc.close();
    }
}
