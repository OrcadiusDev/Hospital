    import java.time.LocalDateTime;
    import java.time.Duration;
        import java.util.InputMismatchException;
    import java.util.Scanner; 
    //as bibliotecas Time sao usadas para salvar em uma variavel o horario atual em que ocorre determinada açao, e depois é tirado a diferença

    public class Sistema {
private Pilha pilha = new Pilha();//Criando aqui essa pilha, ela é referenciada em outras classes para impedir de criar mais de uma e gerar problemas no historico



    Scanner teclado = new Scanner(System.in);



   private FilaEncadeadaComum comum = new FilaEncadeadaComum(pilha,this);//aqui Pilha é passado como parametro a classe que usara ela

    private FilaEncadeadaPrioritaria prioritaria = new FilaEncadeadaPrioritaria(pilha,this);//o mesmo acontece ao referenciar a pilha aqui

    Usuario usuario = new Usuario();

    
    
public static long tempoTotalAtendimento = 0;



    public void  Menu(){

        int opcao = -1;
        do{
        try{
        
        System.out.println("Bem vindo ao Hospital, digite o número correspondente a opcao desejada");
System.out.println("1 - Cadastrar Paciente");
System.out.println("2 - Chamar próximo Paciente");
System.out.println("3 - Excluir ultimo paciente do histórico");
System.out.println("4 - Exibir relatório de dados");
System.out.println("5 - Exibir histórico de atendimentos completo");
System.out.println("6 - Fechar programa");
opcao = teclado.nextInt();

        switch (opcao){
            case 1:
                Cadastrar();
                
                break;
        case 2:
                ChamarProximo();
                
                break;
        case 3:
                pilha.removeTopo();
               break;
               
        
        case 4:
                Relatorio();
                break;
        case 5: 

                pilha.exibirPilha();
                break;
        case 6:
                System.out.println("Fechando Programa...");
                break;
        


        default:
        System.out.println("Opcao inválida, tente novamente");

        

}}catch(InputMismatchException e ){
        teclado.nextLine();
        System.out.println("Digite uma opção valida");}
        
        }while(opcao != 6);   



        }
        


        public void iniciarDoutor(){
             

            
        }


        public void Cadastrar()/*Esse metodo é responsavel por cadastrar o paciente corretamente e envialo para a fila que corresponde ao seu tipo de atendimento */
        {
        teclado.nextLine();
        System.out.println("Insira o Nome do paciente: " );
        String nome = teclado.nextLine();
        LocalDateTime tempoChegada = LocalDateTime.now();
        
               String tipoAtendimento = "";
               int prioridade = -1;
        try{    

                System.out.println("Insira uma opção referente ao tipo de atendimento: " );
                System.out.println("0 - PACIENTE COMUM " );    
                System.out.println("1 - PACIENTE PRIORITÁRIO (Idosos, gestantes, deficientes, urgência)" ); 
                prioridade = teclado.nextInt();

                Usuario usuario = new Usuario();
                LocalDateTime tempoSaida = null;
                usuario.preencher(nome, tipoAtendimento, prioridade, tempoChegada, tempoSaida);


                if (prioridade == 0) {

                tipoAtendimento = "PACIENTE COMUM";
                        usuario.preencher(nome, tipoAtendimento, prioridade, tempoChegada, tempoSaida);
                        comum.enqueueComum(usuario);
                        
                }
        
        
                 else if (prioridade == 1) {
                
                tipoAtendimento = "PACIENTE PRIORITARIO";
                        usuario.preencher(nome, tipoAtendimento, prioridade, tempoChegada, tempoSaida);
                        prioritaria.enqueuePrioritaria(usuario);
                        
                }
                



                else {System.out.println("Opção inválida, tente novamente" );}
        usuario.setDoutor("Walter White");

        
}
       catch(InputMismatchException e){
        teclado.nextLine();
        System.out.println("Somente é aceito números para a Opção");} 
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

public long calcularTempoAtendimento(Usuario usuario){//este é o metodo responsavel por calcular o tempo de atendimento, ou seja, a diferença entre o horario de inicio e o de saida, e devolver isso em minutos
{
        
        if(usuario.getTempoChegada() == null || usuario.getTempoSaida() == null){return 0;}


        Duration duracao = Duration.between(usuario.getTempoChegada(), usuario.getTempoSaida());
        
                return duracao.toMinutes();

        }
}


public void Relatorio(){

        System.out.println("No total " + (comum.contadorFilaComum + prioritaria.contadorFilaPrioritaria) + " pessoas estão esperando para serem atendidas");
        System.out.println(comum.contadorFilaComum + " pessoas estão esperando para serem atendidas na fila Comum");
        System.out.println(prioritaria.contadorFilaPrioritaria + " pessoas estão esperando para serem atendidas na fila Prioritaria");
        System.out.println( "Total de pacientes atendidos: "+ pilha.contagemPilha() );

        if(pilha.contagemPilha() >= 1)//para não exibir tempo 0 quando ninguem foi atendido ainda, retorna somente um texto para informar a ausencia de pacientes atendidos para realizar o calculo
        {
                double mediaTempoAtendimento = (double)tempoTotalAtendimento / pilha.contagemPilha();
        System.out.printf("%.2f minutos é o tempo médio para ser atendido\n", mediaTempoAtendimento); }

        else{System.out.println("Aguardando atendimentos para calcular o tempo médio de atendimento");}      
       
    }
    

    }
 
    
    

    




    




