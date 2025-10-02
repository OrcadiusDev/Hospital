    import java.time.LocalDateTime;
    import java.time.Duration;
        import java.util.InputMismatchException;
    import java.util.Scanner; 
    

    public class Sistema {
private Pilha pilha = new Pilha();
    Scanner teclado = new Scanner(System.in);
   private FilaEncadeadaComum comum = new FilaEncadeadaComum(pilha);
    private FilaEncadeadaPrioritaria prioritaria = new FilaEncadeadaPrioritaria(pilha);
    Usuario usuario = new Usuario();

long tempoMedioAtendimento = 0;



    public void  Menu(){
        int opcao;
        do{
        System.out.println("Bem vindo ao Hospital, digite o numero correspondente a opcao desejada");
System.out.println("1 - Cadastrar Paciente");
System.out.println("2 - Chamar proximo Paciente");
System.out.println("3 - Excluir ultimo Cadastro");
System.out.println("4 - Exibir relatorio de dados");
System.out.println("5 - Fechar programa");
opcao = teclado.nextInt();

        switch (opcao){
            case 1:
                Cadastrar();
                
                break;
        case 2:
                ChamarProximo();
                break;
        case 3:
               break;
        
        case 4:
                Relatorio();
                break;
        case 5: 
                break;

        


        default:
        System.out.println("Opcao invalida, tente novamente");
        }
        }while(opcao != 5);   
        


        }
        


        public void iniciarDoutor(){
             

            
        }


        public void Cadastrar()/*Esse metodo é responsavel por cadastrar o paciente corretamente e envialo para a fila que corresponde ao seu tipo de atendimento */
        {
        
        System.out.println("Insira o Nome do paciente: " );
        String nome = teclado.nextLine();
        LocalDateTime tempoChegada = LocalDateTime.now();
        
               String tipoAtendimento = "";
               int prioridade = -1;
        try{    

                System.out.println("Insira uma opcao referente ao tipo de atendimento: " );
                System.out.println("0 - CLIENTE COMUM " );    
                System.out.println("1 - CLIENTE PRIORITARIO (Idosos, gestantes, deficientes, urgencia)" ); 
                prioridade = teclado.nextInt();

                Usuario usuario = new Usuario();
                LocalDateTime tempoSaida = null;
                usuario.preencher(nome, tipoAtendimento, prioridade, tempoChegada, tempoSaida);


                if (prioridade == 0){
                tipoAtendimento = "CLIENTE COMUM";
                        usuario.preencher(nome, tipoAtendimento, prioridade, tempoChegada, tempoSaida);
                        comum.enqueueComum(usuario);
                        
                }
        
        
                 else if (prioridade == 1) {
                
                tipoAtendimento = "CLIENTE PRIORITARIO";
                        usuario.preencher(nome, tipoAtendimento, prioridade, tempoChegada, tempoSaida);
                        prioritaria.enqueuePrioritaria(usuario);
                        
                }
                



                else {System.out.println("Opcao invalida, tente novamente" );}
        
}
       catch(InputMismatchException e){System.out.println("Somente é aceito numeros para a Opcao");} 
 }


       

        public void ChamarProximo()/*Esse é o metodo responsavel por indentificar quem deve ser chamado, 
        caso nao haja ninguem na fila prioritaria, o proximo da fila comum sera atendido*/
        {
                if(!prioritaria.isEmptyPrioritaria()){
                        prioritaria.dequeuePrioritaria();
                        
                }


                else if (!comum.isEmptyComum()) {
                        comum.dequeueComum();
                    
                }

                else {
                        System.out.println("Ambas as filas Comum e Prioritaria estao vazias");

                }



        }

public static long tempoAtendimento(LocalDateTime tempoEntrada,LocalDateTime tempoSaida, long tempoMedioAtendimento){
        


        Duration duracao = Duration.between(tempoEntrada, tempoSaida);
        tempoMedioAtendimento += duracao.toMinutes();
                return duracao.toMinutes();
        }



public void Relatorio(){

        System.out.println((comum.contadorFilaComum + prioritaria.contadorFilaPrioritaria) + " pessoas estão esperando para serem atendidas");
        System.out.println(comum.contadorFilaComum + "estão esperando para serem atendidas na fila Comum");
        System.out.println(prioritaria.contadorFilaPrioritaria + "estão esperando para serem atendidas na fila Prioritaria");
        System.out.println(pilha.contagemPilha() + "já foram atendidos, sendo eles:");
       // System.out.println(comum.contadorFilaComum + "Pacientes Comuns");
        //System.out.println(prioritaria.contadorFilaPrioritaria + "Pacientes Prioritarios");
        System.out.println(tempoMedioAtendimento / pilha.contagemPilha() + "é o tempo medio para ser atendido");        
        System.out.println();
    }
    

    }
 
    
    

    




    




