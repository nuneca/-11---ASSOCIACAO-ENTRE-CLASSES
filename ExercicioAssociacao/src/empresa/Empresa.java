package empresa;

public class Empresa {

    private String nome;
    private Funcionario[] funcionarios;
    private Cliente[] clientes;
    private int totalFuncionarios;
    private int totalClientes;

    public Empresa(String nome) {
        this.nome = nome;
        this.funcionarios = new Funcionario[5];   // até 5 funcionários
        this.clientes = new Cliente[10];           // até 10 clientes
        this.totalFuncionarios = 0;
        this.totalClientes = 0;
    }

    public void adicionarFuncionario(String nome, String cargo, double salario) {
        if (totalFuncionarios < funcionarios.length) {
            funcionarios[totalFuncionarios] = new Funcionario(nome, cargo, salario);
            totalFuncionarios++;
            System.out.println("Funcionário '" + nome + "' adicionado com sucesso!");
        } else {
            System.out.println("Limite de funcionários atingido!");
        }
    }

    public void adicionarCliente(String nome, String email) {
        if (totalClientes < clientes.length) {
            clientes[totalClientes] = new Cliente(nome, email);
            totalClientes++;
            System.out.println("Cliente '" + nome + "' adicionado com sucesso!");
        } else {
            System.out.println("Limite de clientes atingido!");
        }
    }

    public void exibirFuncionarios() {
        System.out.println("\n=== Funcionários de " + nome + " ===");
        if (totalFuncionarios == 0) {
            System.out.println("Nenhum funcionário cadastrado.");
            return;
        }
        for (int i = 0; i < totalFuncionarios; i++) {
            System.out.println(funcionarios[i]);
        }
    }

    public void exibirClientes() {
        System.out.println("\n=== Clientes de " + nome + " ===");
        if (totalClientes == 0) {
            System.out.println("Nenhum cliente cadastrado.");
            return;
        }
        for (int i = 0; i < totalClientes; i++) {
            System.out.println(clientes[i]);
        }
    }

    public void calcularFolhaSalarial() {
        double total = 0;
        for (int i = 0; i < totalFuncionarios; i++) {
            total += funcionarios[i].getSalario();
        }
        System.out.println("\n=== Folha Salarial de " + nome + " ===");
        System.out.printf("Total gasto em salários: R$ %.2f%n", total);
    }
}