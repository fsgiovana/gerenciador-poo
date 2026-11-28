public class tarefaAcademica extends tarefa {

    public tarefaAcademica(String nome, String prazo, String prioridade) {
        super(nome, prazo, prioridade);
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("[acadêmica] " + getNome()
                + " | prazo: " + getPrazo()
                + " | prioridade: " + getPrioridade());
    }
}