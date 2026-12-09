
public class ControleJogo {

    private Dicas dicas = new Dicas();

    public String processarComando(String comando) {

        comando = comando.trim();

        // Solicitar uma dica
        if (comando.equalsIgnoreCase("DICA")) {

            if (dicas.solicitarDica()) {
                return "DICA";
            }

            return null;
        }

        // Encerrar o jogo
        if (comando.equalsIgnoreCase("SAIR")) {
            return "SAIR";
        }

        // Verificar se foi digitada uma letra
        if (comando.length() == 1 &&
            Character.isLetter(comando.charAt(0))) {

            return comando.toUpperCase();

        }

        System.out.println("Comando invalido!");
        System.out.println("Digite uma letra ou DICA.");

        return null;
    }

    public void novaRodada() {

        dicas.reiniciar();

    }
}
