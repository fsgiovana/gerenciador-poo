import java.util.Scanner;

public class gerenciador {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        gerenciadorTarefas gerenciador = new gerenciadorTarefas();

        int opcao = 0;

        while (opcao != 6) {

            System.out.println("\n-- gerenciador de tarefas --\n");
            System.out.println("1 - adicionar tarefa");
            System.out.println("2 - editar tarefa");
            System.out.println("3 - remover tarefa");
            System.out.println("4 - exibir lista de tarefas");
            System.out.println("5 - limpar lista de tarefas");
            System.out.println("6 - sair");
            System.out.print("\nescolha uma opção: ");

            opcao = lerInteiro(entrada);

            switch (opcao) {

                case 1:
                    System.out.println("\nqual atividade deseja inserir?");
                    String nome = entrada.nextLine();

                    System.out.println("\ninsira o prazo (dd/mm/aa):");
                    String prazo = entrada.nextLine();

                    String prioridade = lerPrioridade(entrada);

                    System.out.println("\nqual o tipo da tarefa?");
                    System.out.println("1 - acadêmica");
                    System.out.println("2 - pessoal");

                    int tipo = lerInteiro(entrada);

                    tarefa novaTarefa = tarefaFactory.criarTarefa(
                            tipo, nome, prazo, prioridade
                    );

                    if (novaTarefa != null) {
                        gerenciador.adicionarTarefa(novaTarefa);
                        System.out.println("\ntarefa adicionada com sucesso!");
                    } else {
                        System.out.println("\ntipo de tarefa inválido!");
                    }

                    break;

                case 2:
                    if (gerenciador.listarTarefas()) {

                        System.out.println("\nqual tarefa deseja editar?");
                        int editar = lerInteiro(entrada);

                        if (editar > 0 && editar <= gerenciador.quantidadeTarefas()) {

                            System.out.println("\ndigite o novo nome da tarefa:");
                            String novoNome = entrada.nextLine();

                            System.out.println("\ndigite o novo prazo:");
                            String novoPrazo = entrada.nextLine();

                            String novaPrioridade = lerPrioridade(entrada);

                            if (gerenciador.editarTarefa(
                                    editar - 1,
                                    novoNome,
                                    novoPrazo,
                                    novaPrioridade
                            )) {
                                System.out.println("\ntarefa editada com sucesso!");
                            }

                        } else {
                            System.out.println("\nposição inválida!");
                        }
                    }

                    break;

                case 3:
                    if (gerenciador.listarTarefas()) {

                        System.out.println("\nqual atividade você deseja remover?");
                        int remover = lerInteiro(entrada);

                        if (gerenciador.removerTarefa(remover - 1)) {
                            System.out.println("\ntarefa removida com sucesso!");
                        } else {
                            System.out.println("\nposição inválida!");
                        }
                    }

                    break;

                case 4:
                    gerenciador.listarTarefas();
                    break;

                case 5:
                    if (gerenciador.limparTarefas()) {
                        System.out.println("\nlista limpa com sucesso!");
                    } else {
                        System.out.println("\na lista já está vazia!");
                    }

                    break;

                case 6:
                    System.out.println("\nprograma encerrado!");
                    break;

                default:
                    System.out.println("\nopção inválida!");
            }
        }

        entrada.close();
    }

    public static int lerInteiro(Scanner entrada) {

        while (!entrada.hasNextInt()) {
            System.out.println("digite um número válido:");
            entrada.nextLine();
        }

        int numero = entrada.nextInt();
        entrada.nextLine();

        return numero;
    }

    public static String lerPrioridade(Scanner entrada) {

        int escolha;

        do {
            System.out.println("\ndefina a prioridade:");
            System.out.println("1 - alta");
            System.out.println("2 - média");
            System.out.println("3 - baixa");

            escolha = lerInteiro(entrada);

            if (escolha < 1 || escolha > 3) {
                System.out.println("\nopção inválida! tente novamente.");
            }

        } while (escolha < 1 || escolha > 3);

        switch (escolha) {
            case 1:
                return "alta";
            case 2:
                return "média";
            default:
                return "baixa";
        }
    }
}