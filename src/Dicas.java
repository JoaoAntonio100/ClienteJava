
public class Dicas {
    private int dicasUtilizadas = 0;
    public boolean solicitarDica() {

     if (dicasUtilizadas < 3) {
         dicasUtilizadas++;

         System.out.println("Solicitando dica ao servidor...");
         System.out.println("Dicas utilizadas: " + dicasUtilizadas + "/3");

          return true;

        }

        System.out.println("Voce ja utilizou as 3 dicas!");
        return false;
    }

    public void reiniciar() {
        dicasUtilizadas = 0;

    }

}
