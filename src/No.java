public class No {

    Usuario paciente = new Usuario();
    No next;

    public No(){

    }
    public void preencher(Usuario paciente){
        this.paciente = paciente;
        this.next = null;
    }
    


}
