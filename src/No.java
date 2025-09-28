

public class No {
    private Usuario usuario;
    public No proximo;

    public void preencher( Usuario usuario){
        this.proximo = null;
        this.usuario = usuario;
    }
    
    public Usuario getUsuario(){
        return this.usuario; 
    }


}
