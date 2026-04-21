package main;

import Entities.Categoria;
import Entities.Despesa;
import Services.DespesaService;

import java.sql.SQLOutput;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        DespesaService despesaService = new DespesaService();
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {

            Menu();
            opcao = scanner.nextInt();
            scanner.nextLine();


            switch (opcao) {
                case 1:
                    cadastrarDespesa(despesaService, scanner);
                break;

                case 2:
                    Listar(despesaService);
                break;

                case 3:
                    buscarPorDescricao(despesaService, scanner);
                break;

                case 4:
                    removerDespesa(despesaService, scanner);
                    break;

                case 5:
                    valorTotalDespesa(despesaService);
                    break;

                case 6:
                    valorTotalCategoria(despesaService, scanner);
                    break;

                case 0:
                    System.out.println("Saindo....");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }


        } while (opcao != 0);

        scanner.close();

    }

    private static void Menu(){
        System.out.println("#######Controle de Despesas######");
        System.out.println(" 1 - Adicionar Despesa");
        System.out.println(" 2 - Listar Despesa");
        System.out.println(" 3 - Buscar Despesa pela Descricao");
        System.out.println(" 4 - Remover Despesa");
        System.out.println(" 5 - Valor Total das Despesas");
        System.out.println(" 6 - Valor Total por Categoria");
        System.out.println(" 0 - Sair");
    }


    private static void cadastrarDespesa(DespesaService service, Scanner scanner) {
        System.out.println("Descricao: ");
        String desc = scanner.nextLine();
        System.out.println("Valor: ");
        Double valor = scanner.nextDouble();
        scanner.nextLine();
        LocalDate date = LocalDate.now();
        System.out.println("Categoria");
        String nomeCategoria = scanner.nextLine();
        Categoria cat = new Categoria(nomeCategoria);

        Despesa despesa = new Despesa(desc, valor, date, cat);
        service.adicionar(despesa);
    }

    private static void Listar(DespesaService service){
        List<Despesa> despesas = service.listarTodos();
        if(despesas.isEmpty()){
            System.out.println("Nao encontramos despesas cadastradas!");
        } else {
            System.out.println("Lista de Despesas!");
            for(Despesa a : despesas)
                System.out.println(a);
        }
    }
    private static void buscarPorDescricao(DespesaService service, Scanner scanner){
        System.out.println("Digite a Descricao da Despesa:");
        String desc = scanner.nextLine();
       List<Despesa> despesasEncontradas = service.buscarPorDescricao(desc);
        if(despesasEncontradas.isEmpty()){
            System.out.println("Nao encontramos despesas com essa descricao!");
        } else {
            System.out.println("Lista de Despesas:");
            System.out.println(despesasEncontradas);
        }
    }
    private static void removerDespesa(DespesaService service, Scanner scanner) {
        System.out.println("Digite a descricao da despesa:");
        String desc = scanner.nextLine();

        List<Despesa> despesasEncontradas = service.buscarPorDescricao(desc);

        if (despesasEncontradas.isEmpty()) {
            System.out.println("Nao encontramos despesas com essa descricao!");
            return;
        }


        System.out.println("\nDespesas encontradas:");
        for (int i = 0; i < despesasEncontradas.size(); i++) {
            System.out.println((i + 1) + ". " + despesasEncontradas.get(i));
        }

        System.out.print("Digite o numero da despesa para remover (1 a " + despesasEncontradas.size() + "): ");
        int indice = scanner.nextInt();
        scanner.nextLine();

        if (indice < 1 || indice > despesasEncontradas.size()) {
            System.out.println("Indice invalido!");
            return;
        }

        Despesa despesaRemovida = service.removerPorIndice(indice -1);

        if (despesaRemovida != null) {
            System.out.println("Despesa removida com sucesso: " + despesaRemovida);
        } else {
            System.out.println("Erro ao remover despesa.");
        }
    }

    private static void valorTotalDespesa(DespesaService service){
       Double total =  service.totalValor();
        System.out.println("Valor total das suas despesas: " + total);
    }

    private static void valorTotalCategoria(DespesaService service, Scanner scanner){
        System.out.println("Insira a Categoria a ser somada: ");
        String cat = scanner.nextLine();
        Double total  = service.totalPorCategoria(cat);
        System.out.println("Total gasto por categoria: " + total);
    }
}

