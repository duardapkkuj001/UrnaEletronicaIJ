package urna;

public class Candidato {

    private String numero;
    private String nome;
    private String partido;
    private String foto;   // caminho da imagem dentro do projeto (ex.: /urna/imagens/11.png)
    private int votos;

    public Candidato(String numero, String nome, String partido, String foto) {
        this.numero = numero;
        this.nome = nome;
        this.partido = partido;
        this.foto = foto;
        this.votos = 0;
    }

    public String getNumero() {
        return numero;
    }

    public String getNome() {
        return nome;
    }

    public String getPartido() {
        return partido;
    }

    public String getFoto() {
        return foto;
    }

    public int getVotos() {
        return votos;
    }

    public void receberVoto() {
        votos++;
    }
}
