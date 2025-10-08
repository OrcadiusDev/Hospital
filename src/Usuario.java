

import java.time.LocalDateTime;

  

public class Usuario {
private String nome;
private String tipoAtendimento;
private int prioridade;


LocalDateTime tempoChegada;
LocalDateTime tempoSaida;
private String Doutor;
private String IDdoutor; 

public void preencher(String nome, String tipoAtendimento, int prioridade, LocalDateTime tempoChegada, LocalDateTime tempoSaida) {
        
        this.nome = nome;
        this.tipoAtendimento = tipoAtendimento;
        this.prioridade = prioridade;
        this.tempoChegada = tempoChegada;
        this.tempoSaida = tempoSaida;
    }

@Override
public String toString()//metodo toString retorna um valor mais agradavel e compreenssivel para o leitor de quem foi atendido, seu tipo de atendimento e o medico responsavel em uma linha de texto
{

    return "\n" + "Nome do Paciente: " + getNome() + " | Tipo de atendimento: " + getTipoAtendimento() + " | Médico responsável: " + getDoutor() + "\n";
}





 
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

    
    public LocalDateTime getTempoChegada() {
        return tempoChegada;
    }

    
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

    public void setTempoChegada(LocalDateTime tempoChegada) {
        this.tempoChegada = tempoChegada;
    }

    public LocalDateTime getTempoSaida() {
        return tempoSaida;
    }

    public void setTempoSaida(LocalDateTime tempoSaida) {
        this.tempoSaida = tempoSaida;
    }

}
