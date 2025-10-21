import java.util.Scanner;

public class GestaoCardapio {
    private int indice = 0;
    private Prato[] pratos = new Prato[50];
    private Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        GestaoCardapio g = new GestaoCardapio();
        g.menu();
    }

    public void criar() {
        if (indice >= pratos.length) {
            System.out.println("Limite de pratos atingido.");
            return;
        }
        Prato p = new Prato();
        p.setId(indice + 1);
        System.out.print("Código: ");
        p.setCodigo(scanner.nextLine());
        System.out.print("Nome: ");
        p.setNome(scanner.nextLine());
        System.out.print("Calorias: ");
        p.setCalorias(Integer.parseInt(scanner.nextLine()));
        System.out.print("Preço: ");
        p.setPreco(Double.parseDouble(scanner.nextLine()));
        System.out.print("Ingredientes: ");
        p.setIngredientes(scanner.nextLine());
        pratos[indice] = p;
        indice++;
        System.out.println("Prato criado com sucesso!");
    }

    public void exibir() {
        System.out.print("Digite o código do prato: ");
        String codigo = scanner.nextLine();
        for (Prato p : pratos) {
            if (p != null && p.getCodigo().equals(codigo)) {
                System.out.println(p.toString());
                return;
            }
        }
        System.out.println("Prato não encontrado.");
    }

    public void excluir() {
        System.out.print("Digite o código do prato: ");
        String codigo = scanner.nextLine();
        for (int i = 0; i < indice; i++) {
            if (pratos[i] != null && pratos[i].getCodigo().equals(codigo)) {
                pratos[i] = null;
            }
        }
        System.out.println("Prato(s) removido(s).");
    }

    public void atualizar() {
        System.out.print("Digite o código do prato: ");
        String codigo = scanner.nextLine();
        for (int i = 0; i < indice; i++) {
            if (pratos[i] != null && pratos[i].getCodigo().equals(codigo)) {
                System.out.print("Novo nome: ");
                pratos[i].setNome(scanner.nextLine());
                System.out.print("Novas calorias: ");
                pratos[i].setCalorias(Integer.parseInt(scanner.nextLine()));
                System.out.print("Novo preço: ");
                pratos[i].setPreco(Double.parseDouble(scanner.nextLine()));
                System.out.print("Novos ingredientes: ");
                pratos[i].setIngredientes(scanner.nextLine());
                System.out.println("Prato atualizado com sucesso!");
                return;
            }
        }
        System.out.println("Prato não encontrado.");
    }

    public void listar() {
        boolean vazio = true;
        for (Prato p : pratos) {
            if (p != null) {
                System.out.println(p.toString());
                vazio = false;
            }
        }
        if (vazio) System.out.println("Nenhum prato cadastrado.");
    }

    public void menu() {
        while (true) {
            System.out.println("\n(C)riar  (E)xibir  (R)emover  (A)tualizar  (L)istar  (S)air");
            String opcao = scanner.nextLine().toUpperCase();
            if (opcao.isEmpty()) continue;
            char letra = opcao.charAt(0);
            switch (letra) {
                case 'C': criar(); break;
                case 'E': exibir(); break;
                case 'R': excluir(); break;
                case 'A': atualizar(); break;
                case 'L': listar(); break;
                case 'S': System.out.println("Saindo..."); System.exit(0);
                default: System.out.println("Opção inválida.");
            }
        }
    }

    
}
