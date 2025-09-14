    import java.util.Scanner; 
    public class sistema {

    Scanner teclado = new Scanner(System.in);
    

    public void  Menu(){
        int opcao;
        do{
        System.out.println("Bem vindo ao Hospital, digite o numero correspondente a opcao desejada");
System.out.println("1 - Cadastrar Paciente");
System.out.println("2 - Chamar proximo Paciente");
System.out.println("3 - Excluir ultimo Cadastro");
System.out.println("4 - Exibir relatorio de dados");
System.out.println("5 - Adicionar Doutor(a) ao plantão");
System.out.println("6 - Fechar programa");
opcao = teclado.nextInt();

        switch (opcao){
            case 1:
                
                
                break;
        case 2:
                
                break;
        case 3:
            
        
        case 4:
             
                break;
        case 5: 
                break;

        case 6: 
                break; 


        default:
        System.out.println("Opcao invalida, tente novamente");
        }
        }while(opcao != 6);   
        


        }
        


        public void iniciarDoutor(){
             System.out.println("Insira seu nome completo: " );
             String Doutor = teclado.nextLine();
             System.out.println("Insira seu ID Medico: " );
            String IDdoutor = teclado.nextLine();

            
        }


        public void Cadastrar(){
        System.out.println("Insira o Nome do paciente: " );
        String nome = teclado.nextLine();
        System.out.println("Insira uma opcao referente ao tipo de atendimento: " );
        System.out.println("0 - CLIENTE COMUM " );    
        System.out.println("1 - CLIENTE PRIORITARIO (Idosos, gestantes, deficientes, urgencia)" );  
        int prioridade = teclado.nextInt();
        
        
       

    }
        
    
    

    




    


}

