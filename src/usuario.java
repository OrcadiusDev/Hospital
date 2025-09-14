public class usuario {
private String nome;
private String tipoAtendimento;
private int prioridade;
private long tempoChegada;
private String Doutor;
private String IDdoutor;

    public usuario(String nome, String tipoAtendimento, int prioridade, long tempoChegada ) {
        this.nome = nome;
        this.tipoAtendimento = tipoAtendimento;
        this.prioridade = prioridade;
        this.tempoChegada = tempoChegada;

    }

 public usuario(String Doutor, String IDdoutor ) {
        this.Doutor = Doutor;
        this.IDdoutor = IDdoutor;

    }



}
