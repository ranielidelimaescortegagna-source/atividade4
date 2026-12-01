import java.util.Scanner;
/* O algoritmo lê a quantidade de funcionarios, a quantidade de vendas de cada funcionário, o valor das vendas. Ele vê quantas vendas maiores e menores que mil foram registradas 
e mostra o total vendido individualmente e da empresa em conjunto. */
public class Empresa {
    public static void main(String[] args) {
        int funcionarios, quantidadeVendas, acimaMeta = 0, abaixoMeta = 0;
        double[][] vendas;
        double[] totais;
        double totalFuncionario = 0, totalEmpresa = 0;
        Scanner entrada = new Scanner(System.in);

        System.out.println("Informe a quantidade de funcionários: ");
        funcionarios = entrada.nextInt();

        vendas = new double[funcionarios][];
        totais = new double[funcionarios];

        for (int fila = 0; fila < funcionarios; fila = fila + 1) {
            System.out.println("Informe a quantidade de vendas do funcionário " + fila + ": ");
            quantidadeVendas = entrada.nextInt();

            vendas[fila] = new double[quantidadeVendas];
            totalFuncionario = 0;

            for (int coluna = 0; coluna < quantidadeVendas; coluna = coluna + 1) {
                System.out.println("Informe o valor da venda [" + fila + "][" + coluna + "]: R$ ");
                vendas[fila][coluna] = entrada.nextDouble();

                totalFuncionario = totalFuncionario + vendas[fila][coluna];
            }

            totais[fila] = totalFuncionario;
            totalEmpresa = totalEmpresa + totalFuncionario;

            if (totais[fila] >= 1000) {
                acimaMeta = acimaMeta + 1;
            } else {
                abaixoMeta = abaixoMeta + 1;
            }
        }

        System.out.println("=== Vendas cadastradas ===");

        for (int fila = 0; fila < funcionarios; fila = fila + 1) {
            System.out.println("Funcionário: " + fila);
            System.out.println("Vendas realizadas: ");

            for (int coluna = 0; coluna < vendas[fila].length; coluna = coluna + 1) {
                System.out.println("Venda [" + fila + "][" + coluna + "]: R$ " + vendas[fila][coluna]);
            }

            System.out.println("Total vendido pelo funcionário: R$ " + totais[fila]);
        }

        System.out.println("=== Resultado da empresa ===");
        System.out.println("Total vendido pela empresa: R$ " + totalEmpresa);
        System.out.println("Funcionários com vendas >= R$ 1.000,00: " + acimaMeta);
        System.out.println("Funcionários com vendas < R$ 1.000,00: " + abaixoMeta);

        entrada.close();
    }
}
