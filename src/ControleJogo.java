import java.util.Locale;

public class ControleJogo {

    public String processarComando(String comando) {

        comando = comando.trim();
        if (comando.equalsIgnoreCase("DICA")) {
            return "DICA";
        }
        if (comando.equalsIgnoreCase("SAIR")) {
            return "SAIR";
        }
        if (comando.length() == 1 &&
            Character.isLetter(comando.charAt(0))) {
            return "LETRA;" + comando.toUpperCase(Locale.ROOT);
        }
        if (comando.matches("\\p{L}+")) {
            return "PALAVRA;" + comando.toUpperCase(Locale.ROOT);
        }

        System.out.println("Comando invalido!");
        System.out.println("Digite uma letra, uma palavra, DICA ou SAIR.");

        return null;
    }

}
