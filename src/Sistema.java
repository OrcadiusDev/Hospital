    import java.time.LocalDateTime;
        import java.util.InputMismatchException;
    import java.util.Scanner; 
    

    public class Sistema {

    Scanner teclado = new Scanner(System.in);
    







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
                
                break;
        case 3:
               break;
        
        case 4:
             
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


        public void Cadastrar(){
         
        System.out.println("Insira o Nome do paciente: " );
        String nome = teclado.nextLine();
        
        
               String tipoAtendimento = "Frase e prioridade aleatorios para depois serem definidos no codigo ";
               int prioridade = 3;
        try{    

                System.out.println("Insira uma opcao referente ao tipo de atendimento: " );
                System.out.println("0 - CLIENTE COMUM " );    
                System.out.println("1 - CLIENTE PRIORITARIO (Idosos, gestantes, deficientes, urgencia)" ); 
                prioridade = teclado.nextInt();

                if (prioridade == 0){
                tipoAtendimento = "CLIENTE COMUM";
                }
        
        
                 else if (prioridade == 1) {
                
                tipoAtendimento = "CLIENTE PRIORITARIO";
                }

                else {System.out.println("Opcao invalida, tente novamente" );}
        
}
       catch(InputMismatchException e){System.out.println("Somente é aceito numeros para a Opcao");  }

       
       
    }
    public void Relatorio(){

        System.out.println((int contadorFilaComum + int contadorFilaPriotitaria) + "estão esperando para serem atendidas");
//System.out.println(contadorFila + "estão esperando para serem atendidas na fila Comum");
//System.out.println(contadorFila + "estão esperando para serem atendidas na fila Prioritaria");
        System.out.println(contadorPilha + "já foram atendidas, sendo elas:");
        System.out.println(contadorFilaComum + "Pacientes Comuns");
        System.out.println(contadorFilaPriotitaria + "Pacientes Prioritarios");
        System.out.println(mediaTempo + "é o tempo medio para ser atendido");        
        System.out.println();

    }   
    
    

    




    


}

