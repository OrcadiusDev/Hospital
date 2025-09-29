public class FilaEncadeadaComum {
    
    No head = null;
    No tail = null;
    int contadorFilaComum = 0;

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
        System.out.println(usuarioRemovido + "foi atendido");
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





}
