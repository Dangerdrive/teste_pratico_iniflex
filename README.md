# Sistema de Gerenciamento de Funcionários

Este projeto Java implementa um sistema completo para gerenciamento de funcionários, atendendo a todos os requisitos especificados no desafio.

## Estrutura do Projeto

O projeto consiste em três classes principais:

1. **Pessoa.java** - Classe base com atributos comuns
2. **Funcionario.java** - Classe que estende Pessoa com atributos específicos
3. **Main.java** - Classe principal com a lógica de execução

## Como Executar

1. Certifique-se de ter o Java JDK 17 ou superior instalado
2. Compile os arquivos: `javac Pessoa.java Funcionario.java Main.java`
3. Execute: `java Main`

## Atendimento aos Requisitos do Desafio

### 1. Classe Pessoa ✅
- Implementada com atributos: `nome` (String) e `dataNascimento` (LocalDate)
- Inclui métodos getters/setters e método para cálculo de idade

### 2. Classe Funcionario ✅
- Estende a classe `Pessoa`
- Adiciona atributos: `salario` (BigDecimal) e `funcao` (String)
- Implementa método `aplicarAumento()` para reajuste salarial

### 3. Classe Principal ✅

#### 3.1 - Inserir todos os funcionários ✅
- Método `popularLista()` cria todos os funcionários na ordem especificada
- Uso de `LocalDate.parse()` com formato "dd/MM/yyyy" para conversão de datas

#### 3.2 - Remover o funcionário "João" ✅
- Método `removerJoao()` utiliza streams para filtrar e remover o funcionário

#### 3.3 - Imprimir todos os funcionários com formatação ✅
- Datas formatadas como "dd/MM/yyyy" usando `DateTimeFormatter`
- Valores numéricos formatados com separador de milhar (ponto) e decimal (vírgula) usando `NumberFormat` com locale pt_BR

#### 3.4 - Aumento de 10% nos salários ✅
- Método `aplicarAumento()` realiza cálculo preciso usando `BigDecimal`
- Preserva a precisão monetária sem erros de arredondamento

#### 3.5 - Agrupar funcionários por função em Map ✅
- Método `agruparPorFuncao()` utiliza `Collectors.groupingBy()` para criar o agrupamento

#### 3.6 - Imprimir funcionários agrupados por função ✅
- Método `imprimirAgrupadosPorFuncao()` exibe a lista organizada por função

#### 3.8 - Imprimir aniversariantes dos meses 10 e 12 ✅
- Método `imprimirAniversariantes()` filtra por mês de nascimento

#### 3.9 - Imprimir funcionário com maior idade ✅
- Método `encontrarMaisVelho()` utiliza `Collections.min()` com comparator personalizado
- Exibe nome e idade calculada corretamente

#### 3.10 - Imprimir funcionários em ordem alfabética ✅
- Método `ordenarPorNome()` utiliza streams com `Comparator.comparing()`

#### 3.11 - Imprimir total dos salários ✅
- Método `calcularTotalSalarios()` soma todos os salários usando `BigDecimal`
- Resultado formatado corretamente

#### 3.12 - Imprimir salários em múltiplos do salário mínimo ✅
- Método `calcularSalariosMinimos()` divide cada salário pelo valor do salário mínimo (R$ 1212,00)
- Utiliza `RoundingMode.HALF_UP` para arredondamento adequado

## Tecnologias e Técnicas Utilizadas

- **Java Time API**: Para manipulação precisa de datas
- **BigDecimal**: Para cálculos monetários exatos
- **Streams API**: Para processamento de coleções de forma funcional
- **NumberFormat**: Para formatação regionalizada de valores numéricos
- **Tratamento de exceções**: Para lidar com possíveis erros de parsing
- **Design OO**: Utilizando herança e encapsulamento adequadamente

## Destaques da Implementação

1. **Precisão monetária**: Uso de BigDecimal evita problemas de arredondamento com ponto flutuante
2. **Cálculo de idade preciso**: Considera se o aniversário já ocorreu no ano corrente
3. **Formatação regionalizada**: Respeita as convenções brasileiras para datas e valores
4. **Código limpo e organizado**: Métodos bem nomeados e responsabilidades separadas
5. **Tratamento de erros**: Prevenção contra falhas no parsing de datas

O projeto demonstra domínio dos conceitos fundamentais de Java, incluindo orientação a objetos, manipulação de datas, cálculos precisos e formatação de saída, atendendo integralmente a todos os requisitos do desafio.