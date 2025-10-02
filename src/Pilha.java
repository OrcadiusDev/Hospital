public class Pilha {
    private No topo = null;
    Usuario usuario;
    private int contadorPilha;


    public void AddTopo(Usuario usuario){

        No novoNo = new No();
        novoNo.preencher(usuario);
        novoNo.proximo = topo;
        topo = novoNo;
        contadorPilha++;
    }


    public boolean isEmpty(){
        if( topo == null){
            return true;
        }
        else {
            return false;
        }
    }


    public Usuario removeTopo(){
        if(isEmpty()){
            System.out.println("O historico esta vazio, portanto nada foi removido");
            return null;
        }
        else{
            Usuario usuarioRemovidoTopo = topo.getUsuario();
            System.out.println( usuarioRemovidoTopo + "foi removido do historico.");
            topo = topo.proximo;
            contadorPilha--;
        return usuarioRemovidoTopo;
    } 
    }

    public int contagemPilha(){
        return contadorPilha;
    }
    
}
