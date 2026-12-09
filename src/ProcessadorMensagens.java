
public class ProcessadorMensagens {

    public static void processar(String mensagem, ControleJogo controle) {
        String[] partes = mensagem.split(";", 2);
        String tipo = partes[0];

     switch (tipo) {

         case "JOGO_INICIADO":
                System.out.println("\nA partida comecou!");
                break;

         case "PALAVRA":
                if (partes.length > 1) {
                    System.out.println("\nPalavra: " + partes[1]);
                }
                break;

         case "LETRA_CORRETA":
                if (partes.length > 1) {
                    System.out.println("\nLetra correta: " + partes[1]);
                }
                break;

         case "LETRA_INCORRETA":
                if (partes.length > 1) {
                    System.out.println("\nLetra incorreta: " + partes[1]);
                }
                break;

         case "DICA":
                if (partes.length > 1) {
                    System.out.println("\nDica: " + partes[1]);
                }
                break;

         case "VENCEDOR":
                if (partes.length > 1) {
                    System.out.println("\nO vencedor foi: " + partes[1]);
                }
                break;

         case "NOVA_RODADA":
                controle.novaRodada();

                if (partes.length > 1) {
                    System.out.println("\nIniciando rodada " + partes[1]);
                }
                break;

         case "JOGO_FINALIZADO":
                System.out.println("\nA partida foi finalizada!");
                break;

         default:
                System.out.println("\nServidor: " + mensagem);
                break;
        }
    }
}
