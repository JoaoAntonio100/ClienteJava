
import java.io.BufferedReader;
import java.io.IOException;

public class ThreadRecebimento implements Runnable {

 private BufferedReader entrada;
 private ControleJogo controle;

  public ThreadRecebimento( 
        BufferedReader entrada,
        ControleJogo controle
   ) {
        this.entrada = entrada;
        this.controle = controle;
         
    }
    @Override   
    public void run() {

      try {

         String mensagem;

         while ((mensagem = entrada.readLine()) != null) {

             System.out.println("\nServidor: " + mensagem);
             System.out.print("Digite uma letra ou comando: ");

         }

         System.out.println("\nServidor encerrou a conexao.");

        } catch (IOException e) {

           System.out.println("\nErro ao receber mensagens do servidor.");

        }
    }
}
