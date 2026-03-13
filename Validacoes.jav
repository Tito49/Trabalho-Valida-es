public class Validacoes {

    public static boolean anoValido(int ano) {
        return !(ano > 2026 || ano < 1884);
    }

    public static String mensagemErroAno(int ano) {
        if (ano > 2026 || ano < 1884) {
            return "Erro: Idade invalida";
        }
        return "";
    }

    public static boolean nomeValido(String nome) {
        return !(nome == null || 
                 nome.trim().isEmpty() || 
                 nome.matches(".*\\d+.*"));
    }

    public static String mensagemErroNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            return "Erro: O nome não pode estar vazio";
        } else if (nome.matches(".*\\d+.*")) {
            return "Erro: O nome não pode conter numeros";
        }
        return "";
    }
}
