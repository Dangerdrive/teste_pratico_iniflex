import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    private static final BigDecimal SALARIO_MINIMO = new BigDecimal("1212.00");
    private static final NumberFormat numberFormat;
    
    static {
        numberFormat = NumberFormat.getInstance(new Locale("pt", "BR"));
        numberFormat.setMinimumFractionDigits(2);
        numberFormat.setMaximumFractionDigits(2);
    }

    public static void main(String[] args) {
        List<Funcionario> funcionarios = popularLista();
        
        System.out.println("=== LISTA COMPLETA DE FUNCIONÁRIOS ===");
        imprimirFuncionarios(funcionarios);
        
        System.out.println("\n=== REMOVENDO JOÃO ===");
        funcionarios = removerJoao(funcionarios);
        imprimirFuncionarios(funcionarios);
        
        System.out.println("\n=== APLICANDO AUMENTO DE 10% ===");
        aplicarAumento(funcionarios, new BigDecimal("10"));
        imprimirFuncionarios(funcionarios);
        
        System.out.println("\n=== FUNCIONÁRIOS AGRUPADOS POR FUNÇÃO ===");
        Map<String, List<Funcionario>> funcionariosPorFuncao = agruparPorFuncao(funcionarios);
        imprimirAgrupadosPorFuncao(funcionariosPorFuncao);
        
        System.out.println("\n=== ANIVERSARIANTES DOS MESES 10 E 12 ===");
        imprimirAniversariantes(funcionarios, Arrays.asList(10, 12));
        
        System.out.println("\n=== FUNCIONÁRIO MAIS VELHO ===");
        encontrarMaisVelho(funcionarios);
        
        System.out.println("\n=== FUNCIONÁRIOS ORDENADOS POR NOME ===");
        List<Funcionario> ordenadosPorNome = ordenarPorNome(funcionarios);
        imprimirFuncionarios(ordenadosPorNome);
        
        System.out.println("\n=== TOTAL DOS SALÁRIOS ===");
        calcularTotalSalarios(funcionarios);
        
        System.out.println("\n=== SALÁRIOS EM MÚLTIPLOS DO SALÁRIO MÍNIMO ===");
        calcularSalariosMinimos(funcionarios, SALARIO_MINIMO);
    }

    public static List<Funcionario> popularLista() {
        List<Funcionario> funcionarios = new ArrayList<>();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        
        try {
            funcionarios.add(new Funcionario("Maria", LocalDate.parse("18/10/2000", formatter), new BigDecimal("2009.44"), "Operador"));
            funcionarios.add(new Funcionario("João", LocalDate.parse("12/05/1990", formatter), new BigDecimal("2284.38"), "Operador"));
            funcionarios.add(new Funcionario("Caio", LocalDate.parse("02/05/1961", formatter), new BigDecimal("9836.14"), "Coordenador"));
            funcionarios.add(new Funcionario("Miguel", LocalDate.parse("14/10/1988", formatter), new BigDecimal("19119.88"), "Diretor"));
            funcionarios.add(new Funcionario("Alice", LocalDate.parse("05/01/1995", formatter), new BigDecimal("2234.68"), "Recepcionista"));
            funcionarios.add(new Funcionario("Heitor", LocalDate.parse("19/11/1999", formatter), new BigDecimal("1582.72"), "Operador"));
            funcionarios.add(new Funcionario("Arthur", LocalDate.parse("31/03/1993", formatter), new BigDecimal("4071.84"), "Contador"));
            funcionarios.add(new Funcionario("Laura", LocalDate.parse("08/07/1994", formatter), new BigDecimal("3017.45"), "Gerente"));
            funcionarios.add(new Funcionario("Heloísa", LocalDate.parse("24/05/2003", formatter), new BigDecimal("1606.85"), "Eletricista"));
            funcionarios.add(new Funcionario("Helena", LocalDate.parse("02/09/1996", formatter), new BigDecimal("2799.93"), "Gerente"));
        } catch (DateTimeParseException e) {
            System.err.println("Erro ao converter data: " + e.getMessage());
        }
        
        return funcionarios;
    }

    public static List<Funcionario> removerJoao(List<Funcionario> funcionarios) {
        return funcionarios.stream()
                .filter(f -> !f.getNome().equalsIgnoreCase("João"))
                .collect(Collectors.toList());
    }

    public static void imprimirFuncionarios(List<Funcionario> funcionarios) {
        System.out.println("-----------------------------------------------------------------------------");
        System.out.printf("%-10s %-15s %-15s %-15s%n", "Nome", "Nascimento", "Salário", "Função");
        System.out.println("-----------------------------------------------------------------------------");
        
        for (Funcionario f : funcionarios) {
            System.out.printf("%-10s %-15s %-15s %-15s%n", 
                f.getNome(), 
                f.getDataNascimentoFormatada(),
                numberFormat.format(f.getSalario()),
                f.getFuncao());
        }
    }

    public static void aplicarAumento(List<Funcionario> funcionarios, BigDecimal percentual) {
        for (Funcionario f : funcionarios) {
            f.aplicarAumento(percentual);
        }
    }

    public static Map<String, List<Funcionario>> agruparPorFuncao(List<Funcionario> funcionarios) {
        return funcionarios.stream()
                .collect(Collectors.groupingBy(Funcionario::getFuncao));
    }

    public static void imprimirAgrupadosPorFuncao(Map<String, List<Funcionario>> funcionariosPorFuncao) {
        for (Map.Entry<String, List<Funcionario>> entry : funcionariosPorFuncao.entrySet()) {
            System.out.println(entry.getKey() + ":");
            for (Funcionario f : entry.getValue()) {
                System.out.println("  - " + f.getNome() + " | Salário: " + numberFormat.format(f.getSalario()));
            }
        }
    }

    public static void imprimirAniversariantes(List<Funcionario> funcionarios, List<Integer> meses) {
        System.out.println("Funcionários que fazem aniversário nos meses " + meses + ":");
        for (Funcionario f : funcionarios) {
            int mesAniversario = f.getDataNascimento().getMonthValue();
            if (meses.contains(mesAniversario)) {
                System.out.println("  - " + f.getNome() + " | " + f.getDataNascimentoFormatada());
            }
        }
    }

    public static void encontrarMaisVelho(List<Funcionario> funcionarios) {
        Funcionario maisVelho = Collections.min(funcionarios, 
                Comparator.comparing(f -> f.getDataNascimento()));
        
        System.out.println("Nome: " + maisVelho.getNome() + 
                         " | Idade: " + maisVelho.getIdade() + " anos" +
                         " | Data de Nascimento: " + maisVelho.getDataNascimentoFormatada());
    }

    public static List<Funcionario> ordenarPorNome(List<Funcionario> funcionarios) {
        return funcionarios.stream()
                .sorted(Comparator.comparing(Pessoa::getNome))
                .collect(Collectors.toList());
    }

    public static void calcularTotalSalarios(List<Funcionario> funcionarios) {
        BigDecimal total = funcionarios.stream()
                .map(Funcionario::getSalario)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        System.out.println("Total dos salários: R$ " + numberFormat.format(total));
    }

    public static void calcularSalariosMinimos(List<Funcionario> funcionarios, BigDecimal salarioMinimo) {
        System.out.println("-----------------------------------------------------------------------------");
        System.out.printf("%-10s %-15s %-25s%n", "Nome", "Salário", "Salários Mínimos");
        System.out.println("-----------------------------------------------------------------------------");
        
        for (Funcionario f : funcionarios) {
            BigDecimal salariosMinimos = f.getSalario().divide(salarioMinimo, 2, RoundingMode.HALF_UP);
            System.out.printf("%-10s %-15s %-25s%n", 
                f.getNome(), 
                numberFormat.format(f.getSalario()),
                numberFormat.format(salariosMinimos) + " salários mínimos");
        }
    }
}