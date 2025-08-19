package br.com.empresa;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;

//3 – Deve conter uma classe Principal para executar as seguintes ações:
public class Principal {
    private static List<Funcionario> funcionarios = new ArrayList<>();
    private static final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final BigDecimal SALARIO_MINIMO = new BigDecimal("1212.00");
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcao;
        do {
            menu();
            opcao = lerInt("Opção: ");
            switch (opcao) {
                case 1 -> inserirPadrao();
                case 2 -> removerJoao();
                case 3 -> Relatorios.listar(funcionarios);
                case 4 -> aumentarSalarios();
                case 5 -> Relatorios.agruparPorFuncao(funcionarios);
                case 6 -> Relatorios.aniversariantes10e12(funcionarios);
                case 7 -> Relatorios.maisVelho(funcionarios);
                case 8 -> Relatorios.listarOrdenadoPorNome(funcionarios);
                case 9 -> Relatorios.totalSalarios(funcionarios);
                case 10 -> Relatorios.salariosMinimos(funcionarios, SALARIO_MINIMO);
                case 0 -> System.out.println("Saindo...");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }

    private static void menu() {
        System.out.println("\n--- MENU ---");

        //3.1 – Inserir todos os funcionários, na mesma ordem e informações da tabela acima.
        System.out.println("1 - Inserir lista padrão");

        //3.2 – Remover o funcionário “João” da lista.
        System.out.println("2 - Remover funcionário João");

        //3.3 – Imprimir todos os funcionários com todas suas informações, sendo que:
        //• informação de data deve ser exibido no formato dd/mm/aaaa;
        //• informação de valor numérico deve ser exibida no formatado com separador de milhar como ponto e decimal como vírgula.
        System.out.println("3 - Listar funcionários");

        //3.4 – Os funcionários receberam 10% de aumento de salário, atualizar a lista de funcionários com novo valor.
        System.out.println("4 - Dar aumento de 10%");

        //3.5 – Agrupar os funcionários por função em um MAP, sendo a chave a “função” e o valor a “lista de funcionários”.
        //3.6 – Imprimir os funcionários, agrupados por função.
        System.out.println("5 - Agrupar funcionários por função e listar");

        //3.8 – Imprimir os funcionários que fazem aniversário no mês 10 e 12.
        System.out.println("6 - Listar aniversariantes (Outubro e Dezembro)");

        //3.9 – Imprimir o funcionário com a maior idade, exibir os atributos: nome e idade.
        System.out.println("7 - Mostrar funcionário mais velho");

        //3.10 – Imprimir a lista de funcionários por ordem alfabética.
        System.out.println("8 - Listar funcionários em ordem alfabética");

        //3.11 – Imprimir o total dos salários dos funcionários.
        System.out.println("9 - Somar salários de todos os funcionários");

        //3.12 – Imprimir quantos salários mínimos ganha cada funcionário, considerando que o salário mínimo é R$1212.00.
        System.out.println("10 - Mostrar salários mínimos por funcionário");

        System.out.println("0 - Sair");
    }

    private static void inserirPadrao() {
        funcionarios.clear();
        funcionarios.add(new Funcionario("Maria", LocalDate.of(2000, 10, 18), new BigDecimal("2009.44"), "Operador"));
        funcionarios.add(new Funcionario("João", LocalDate.of(1990, 5, 12), new BigDecimal("2284.38"), "Operador"));
        funcionarios.add(new Funcionario("Caio", LocalDate.of(1961, 5, 2), new BigDecimal("9836.14"), "Coordenador"));
        funcionarios.add(new Funcionario("Miguel", LocalDate.of(1988, 10, 14), new BigDecimal("19119.88"), "Diretor"));
        funcionarios.add(new Funcionario("Alice", LocalDate.of(1995, 1, 5), new BigDecimal("2234.68"), "Recepcionista"));
        funcionarios.add(new Funcionario("Heitor", LocalDate.of(1999, 11, 19), new BigDecimal("1582.72"), "Operador"));
        funcionarios.add(new Funcionario("Arthur", LocalDate.of(1993, 3, 31), new BigDecimal("4071.84"), "Contador"));
        funcionarios.add(new Funcionario("Laura", LocalDate.of(1994, 7, 8), new BigDecimal("3017.45"), "Gerente"));
        funcionarios.add(new Funcionario("Heloísa", LocalDate.of(2003, 5, 24), new BigDecimal("1606.85"), "Eletricista"));
        funcionarios.add(new Funcionario("Helena", LocalDate.of(1996, 9, 2), new BigDecimal("2799.93"), "Gerente"));
        System.out.println("Lista padrão carregada.");
    }

    private static void removerJoao() {
        boolean removed = funcionarios.removeIf(f -> f.getNome().equalsIgnoreCase("João"));
        System.out.println(removed ? "João removido." : "Nenhum João encontrado.");
    }

    private static void aumentarSalarios() {
        for (Funcionario f : funcionarios) {
            f.setSalario(f.getSalario().multiply(new BigDecimal("1.10")));
        }
        System.out.println("Aumento de 10% aplicado.");
    }

    private static int lerInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido.");
            }
        }
    }
}
