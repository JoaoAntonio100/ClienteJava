import java.net.Socket;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.Scanner;

public class Cliente {

    private static final String IP_SERVIDOR = "127.0.0.1";
    private static final int PORTA = 12345;

 public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);
  try {
    System.out.println("JOGO DE FORCA");

    System.out.println("Cliente Java iniciado!");
    System.out.println("Aguardando configuracao do servidor...");
    System.out.print("Digite seu nome: ");
    String nome = teclado.nextLine();


         Socket socket = new Socket(IP_SERVIDOR, PORTA);

         System.out.println("\nConectado ao servidor!");
         System.out.println("Jogador: " + nome);

          BufferedReader entrada = new BufferedReader(
            new InputStreamReader(socket.getInputStream())
            );

        
             PrintWriter saida = new PrintWriter(
                socket.getOutputStream(), true
            );
         
        saida.println(nome);
        ControleJogo controle = new ControleJogo();
            ThreadRecebimento recebimento =
                new ThreadRecebimento(entrada, controle);
            Thread thread = new Thread(recebimento);
            thread.start();

            String mensagem;

            while ((mensagem = teclado.nextLine()) != null) {
             String comando = controle.processarComando(mensagem);
                 if (comando != null) {
                 saida.println(comando);
                 if (comando.equalsIgnoreCase("SAIR")) {
              break;
                 }

             }

            }
         socket.close();

     } catch (IOException e) {
          System.out.println("\nNao foi possivel conectar ao servidor.");
         System.out.println("Verifique o IP e a porta.");

  }

        teclado.close();
    }

}

