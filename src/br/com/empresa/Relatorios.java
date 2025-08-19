package br.com.empresa;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class Relatorios {
    private static final DateTimeFormatter DATE_BR = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DecimalFormatSymbols PTBR = new DecimalFormatSymbols(new Locale("pt", "BR"));
    private static final DecimalFormat MONEY = new DecimalFormat("#,##0.00", PTBR);

    public static void listar(List<Funcionario> lista) {
        System.out.println("\n--- Lista de Funcionários ---");
        System.out.println("---------------------------------------------------------------");
        System.out.println(String.format("%-10s | %-10s | %20s | %-10s",
                           "Nome","Data Nascimento","Salário","Função"));
        System.out.println("---------------------------------------------------------------");
        for (Funcionario f : lista) {
            System.out.println(formatFuncionario(f));
        }
    }

    public static void listarOrdenadoPorNome(List<Funcionario> lista) {
        System.out.println("\n--- Funcionários em ordem alfabética ---");
        lista.stream()
                .sorted(Comparator.comparing(Funcionario::getNome, String.CASE_INSENSITIVE_ORDER))
                .forEach(f -> System.out.println(formatFuncionario(f)));
    }

    public static void agruparPorFuncao(List<Funcionario> lista) {
        System.out.println("\n--- Funcionários agrupados por função ---");
        Map<String, List<Funcionario>> mapa = lista.stream()
                .collect(Collectors.groupingBy(Funcionario::getFuncao));
        mapa.forEach((funcao, funcionarios) -> {
            System.out.println(funcao + ":");
            for (Funcionario f : funcionarios) {
                System.out.println("  - " + f.getNome());
            }
        });
    }

    public static void aniversariantes10e12(List<Funcionario> lista) {
        System.out.println("\n--- Aniversariantes dos meses 10 e 12 ---");
        lista.stream()
                .filter(f -> {
                    int m = f.getDataNascimento().getMonthValue();
                    return m == 10 || m == 12;
                })
                .forEach(f -> System.out.println(f.getNome() + " - " + f.getDataNascimento().format(DATE_BR)));
    }

    public static void maisVelho(List<Funcionario> lista) {
        Optional<Funcionario> opt = lista.stream()
                .min(Comparator.comparing(Funcionario::getDataNascimento));
        if (opt.isPresent()) {
            Funcionario f = opt.get();
            int idade = Period.between(f.getDataNascimento(), LocalDate.now()).getYears();
            System.out.println("\n--- Funcionário mais velho ---");
            System.out.println(f.getNome() + " - " + idade + " anos");
        } else {
            System.out.println("Lista vazia.");
        }
    }

    public static void totalSalarios(List<Funcionario> lista) {
        BigDecimal total = lista.stream()
                .map(Funcionario::getSalario)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        System.out.println("\nTotal dos salários: R$ " + MONEY.format(total));
    }

    public static void salariosMinimos(List<Funcionario> lista, BigDecimal salarioMinimo) {
        System.out.println("\n--- Quantos salários mínimos cada funcionário ganha ---");
        for (Funcionario f : lista) {
            BigDecimal qtd = f.getSalario().divide(salarioMinimo, 2, RoundingMode.HALF_UP);
            System.out.println(f.getNome() + ": " + qtd + " salários mínimos");
        }
    }

    public static String formatFuncionario(Funcionario f) {
        return String.format("%-10s | %15s | %20s | %-16s",
                f.getNome(),
                f.getDataNascimento().format(DATE_BR),
                "R$ " + MONEY.format(f.getSalario()),
                f.getFuncao());
    }
}

