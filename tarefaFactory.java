public class tarefaFactory {

    public static tarefa criarTarefa(int tipo, String nome, String prazo, String prioridade) {

        switch (tipo) {

            case 1:
                return new tarefaAcademica(nome, prazo, prioridade);

            case 2:
                return new tarefaPessoal(nome, prazo, prioridade);

            default:
                return null;
        }
    }
}