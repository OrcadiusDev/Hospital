
import java.time.LocalDateTime;

  

public class Usuario {
private String nome;
private String tipoAtendimento;
private int prioridade;
//private long tempoChegada foi de arrasta, LocalDateTime é um pacote melhor a se usar ;

LocalDateTime tempoChegada = LocalDateTime.now();
private String Doutor;
private String IDdoutor; 

public void preencher(String nome, String tipoAtendimento, int prioridade, LocalDateTime tempoChegada) {
        
        this.nome = nome;
        this.tipoAtendimento = tipoAtendimento;
        this.prioridade = prioridade;
        this.tempoChegada = tempoChegada;
        
    }

 /*public Usuario(String Doutor, String IDdoutor ) {
        this.Doutor = Doutor;
        this.IDdoutor = IDdoutor;

    }
*/
 public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getTipoAtendimento() {
        return tipoAtendimento;
    }

    public void setTipoAtendimento(String tipoAtendimento) {
        this.tipoAtendimento = tipoAtendimento;
    }

    public int getPrioridade() {
        return prioridade;
    }

    /*public void setPrioridade(int prioridade) {
        this.prioridade = prioridade;
    }
    */
    public LocalDateTime getTempoChegada() {
        return tempoChegada;
    }

    /* public void setTempoChegada(LocalDateTime tempoChegada) {
        this.tempoChegada = tempoChegada;
    }
    */
    public String getDoutor() {
        return Doutor;
    }

     public void setDoutor(String doutor) {
        Doutor = doutor;
    }
    
    public String getIDdoutor() {
        return IDdoutor;
    }

    public void setIDdoutor(String IDdoutor) {
        this.IDdoutor = IDdoutor;
    }

}
