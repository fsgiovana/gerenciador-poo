import java.util.ArrayList;

public class gerenciadorTarefas {

    private ArrayList<tarefa> listaTarefas = new ArrayList<>();

    public void adicionarTarefa(tarefa novaTarefa) {
        listaTarefas.add(novaTarefa);
    }

    public boolean editarTarefa(int posicao, String nome, String prazo, String prioridade) {

        if (posicao >= 0 && posicao < listaTarefas.size()) {

            tarefa tarefaSelecionada = listaTarefas.get(posicao);

            tarefaSelecionada.setTitulo(nome);
            tarefaSelecionada.setPrazo(prazo);
            tarefaSelecionada.setPrioridade(prioridade);

            return true;
        }

        return false;
    }

    public boolean removerTarefa(int posicao) {

        if (posicao >= 0 && posicao < listaTarefas.size()) {
            listaTarefas.remove(posicao);
            return true;
        }

        return false;
    }

    public boolean listarTarefas() {

        if (listaTarefas.isEmpty()) {
            System.out.println("\na lista está vazia!");
            return false;
        }

        System.out.println("\n-- lista de tarefas --\n");

        for (int i = 0; i < listaTarefas.size(); i++) {
            System.out.print((i + 1) + " - ");
            listaTarefas.get(i).exibirDetalhes();
        }

        return true;
    }

    public boolean limparTarefas() {

        if (listaTarefas.isEmpty()) {
            return false;
        }

        listaTarefas.clear();
        return true;
    }

    public int quantidadeTarefas() {
        return listaTarefas.size();
    }
}