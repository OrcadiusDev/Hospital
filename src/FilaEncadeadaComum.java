
import java.time.LocalDateTime;

public class FilaEncadeadaComum {
   private Pilha pilha;//a pilha unica da classe Sistema é referenciada aqui, e todos os devidos metodos manipulam somente essa pilha

    Usuario usuario = new Usuario();
    private final Sistema sistema;
    No head = null;
    No tail = null;
    int contadorFilaComum = 0;
    
    public FilaEncadeadaComum(Pilha pilha, Sistema sistema){
        this.pilha = pilha;
        this.sistema = sistema;
    }
    
    public boolean isEmptyComum(){
        if (contadorFilaComum == 0){
            return true;
        }
        else {
        return false;}

    }

    public void enqueueComum(Usuario usuario)//adiciona uma pessoa no final da fila
    {
        No novoNo = new No();
        novoNo.preencher(usuario);
        if(isEmptyComum()){
            head= novoNo;
            tail = novoNo;
        }else{
        tail.proximo = novoNo;}
        tail = novoNo;
        contadorFilaComum++;
    }

    public Usuario dequeueComum()//remove e retorna quem esta no inicio da fila, aqui quem será atendido
    {
        if(isEmptyComum()){

            return null;
        }
        Usuario usuarioRemovido = head.getUsuario();
        head = head.proximo;
        if(isEmptyComum()){
            tail = null;
        }
        usuarioRemovido.setTempoSaida(LocalDateTime.now());

        long tempoAtendimentoAtual = sistema.calcularTempoAtendimento(usuarioRemovido);//variavel de cada paciente que guarda o tempo que demorou até ele ser atendido, aqui ela só recebe o que o metodo calcularTempoAtendimento faz

        sistema.tempoTotalAtendimento += tempoAtendimentoAtual;// a variavel inicial tempoTotalAtendimentos(usada para o calculo de media de tempo de atendimento) recebe o valor desse ultimo atendimento e soma com o valor que ja tinha



        System.out.println("Atendido na fila Comum: "+ usuarioRemovido );
        System.out.println("Tempo de atendimento:"+ tempoAtendimentoAtual + " minuto");//somente o tempo de atendimento do usuario mencionado acima

        Atendimento(usuarioRemovido);
        pilha.AddTopo(usuarioRemovido);

        

        contadorFilaComum--;
        return usuarioRemovido;

    }
    public Usuario peekComum()//sem remover nada, devolve quem se encontra no inicio da fila
    {
        if(isEmptyComum()){
            System.out.println("A fila esta vazia");
            return null;
        }

        return head.getUsuario();
    }

    public String Atendimento(Usuario usuarioRemovido){
        String infoAtendimento = (usuarioRemovido +" Foi consultado pelo Dr " + usuario.getDoutor());
        return infoAtendimento;
}





}
