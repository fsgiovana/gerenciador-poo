public abstract class tarefa {

    private String tarefa;
    private String prazo;
    private String prioridade;

    public tarefa(String nome, String prazo, String prioridade) {
        this.tarefa = nome;
        this.prazo = prazo;
        this.prioridade = prioridade;
    }

    public String getNome() {
        return tarefa;
    }

    public String getPrazo() {
        return prazo;
    }

    public String getPrioridade() {
        return prioridade;
    }

    public void setTitulo(String titulo) {
        this.tarefa = titulo;
    }

    public void setPrazo(String prazo) {
        this.prazo = prazo;
    }

    public void setPrioridade(String prioridade) {
        this.prioridade = prioridade;
    }

    public abstract void exibirDetalhes();
}