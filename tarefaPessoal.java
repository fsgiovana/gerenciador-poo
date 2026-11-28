public class tarefaPessoal extends tarefa {

    public tarefaPessoal(String nome, String prazo, String prioridade) {
        super(nome, prazo, prioridade);
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("[pessoal] " + getNome()
                + " | prazo: " + getPrazo()
                + " | prioridade: " + getPrioridade());
    }
}