public class FilaEncadeadaPrioritaria {
    private Pilha pilha;
    Usuario usuario = new Usuario();
    
No head = null;
    No tail = null;
    int contadorFilaPrioritaria = 0;


 public FilaEncadeadaPrioritaria(Pilha pilha){
        this.pilha = pilha;
    }


    public boolean isEmptyPrioritaria(){
        if (contadorFilaPrioritaria == 0){
            return true;
        }
        else {
        return false;}

    }

    public void enqueuePrioritaria(Usuario usuario)//adiciona uma pessoa no final da fila
    {
        No novoNo = new No();
        novoNo.preencher(usuario);
        if(isEmptyPrioritaria()){
            head= novoNo;
            tail = novoNo;
        }else{
        tail.proximo = novoNo;}
        tail = novoNo;
        contadorFilaPrioritaria++;
    }

    public Usuario dequeuePrioritaria()//remove e retorna quem esta no inicio da fila, aqui quem será atendido
    {
        if(isEmptyPrioritaria()){

            return null;
        }
        Usuario usuarioRemovido = head.getUsuario();
        head = head.proximo;
        if(isEmptyPrioritaria()){
            tail = null;
        }
        System.out.println(usuarioRemovido + "foi atendido");
        Atendimento(usuarioRemovido);
        pilha.AddTopo(usuarioRemovido);
        contadorFilaPrioritaria--;
        return usuarioRemovido;

    }
    public Usuario peekPrioritaria()//sem remover nada, devolve quem se encontra no inicio da fila
    {
        if(isEmptyPrioritaria()){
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

