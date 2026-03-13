public class Pessoa {
    private String nome;
    private int ano;

    // Construtor Padrão
    public Pessoa() {
        this.nome = "Sem Nome";
        this.ano = 2000;
    }

    // Getters e Setters com as validações
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (Validacoes.nomeValido(nome)) {
            this.nome = nome;
        } else {
            System.out.println(Validacoes.mensagemErroNome(nome));
        }
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        if (Validacoes.anoValido(ano)) {
            this.ano = ano;
        } else {
            System.out.println(Validacoes.mensagemErroAno(ano));
        }
    }

    public void saudacao() {
        System.out.println("Olá! Meu nome é " + nome + " e nasci em " + ano);
    }

    @Override
    public String toString() {
        return "Nome: " + nome + " | Ano: " + ano;
    }
}
