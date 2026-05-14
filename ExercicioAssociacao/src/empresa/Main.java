package empresa;

public class Main {

    public static void main(String[] args) {

        Empresa empresa = new Empresa("TecProg");

        empresa.adicionarFuncionario("Julia", "Desenvolvedora", 5500.00);
        empresa.adicionarFuncionario("Marcos", "Gerente de TI", 8000.00);
        empresa.adicionarFuncionario("Lucas", "Designer", 4200.00);
        empresa.adicionarFuncionario("Rafael ", "Analista", 6300.00);

        empresa.adicionarCliente("João ", "joao@email.com");
        empresa.adicionarCliente("Mariana ", "mariana@email.com");
        empresa.adicionarCliente("Pedro ", "pedro@email.com");

        empresa.exibirFuncionarios();

        empresa.exibirClientes();

        empresa.calcularFolhaSalarial();
    }
}