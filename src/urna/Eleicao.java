package urna;

import java.util.ArrayList;

public class Eleicao {

    private ArrayList<Candidato> candidatos;
    private int votosBrancos;
    private int votosNulos;

    public Eleicao() {
        candidatos = new ArrayList<Candidato>();
        votosBrancos = 0;
        votosNulos = 0;

        // Candidatos FICTÍCIOS: troque pelos da sua turma ou cidade
        candidatos.add(new Candidato("11", "Darth Vader", "Partido do Império Galáctico", "/urna/imagens/11.png"));
        candidatos.add(new Candidato("22", "Princesa Leia", "Partido da Aliança Rebelde", "/urna/imagens/22.png"));
        candidatos.add(new Candidato("33", "R2D2", "Partido dos Droides", "/urna/imagens/33.png"));
        candidatos.add(new Candidato("44", "C-3PO", "Partido dos Robozin", "/urna/imagens/44.png"));
    }

    public Candidato buscarCandidato(String numero) {
        for (Candidato c : candidatos) {
            if (c.getNumero().equals(numero)) {
                return c;
            }
        }
        return null; // nenhum candidato com esse número
    }

    public void registrarVoto(Candidato candidato) {
        candidato.receberVoto();
    }

    public void registrarBranco() {
        votosBrancos++;
    }

    public void registrarNulo() {
        votosNulos++;
    }

    public int getTotalVotosCandidatos() {
        int total = 0;
        for (Candidato c : candidatos) {
            total += c.getVotos();
        }
        return total;
    }

    public int getTotalGeral() {
        return getTotalVotosCandidatos() + votosBrancos + votosNulos;
    }

    public int getVotosBrancos() {
        return votosBrancos;
    }

    public int getVotosNulos() {
        return votosNulos;
    }

    public ArrayList<Candidato> getCandidatosPorVotos() {
        ArrayList<Candidato> copia = new ArrayList<Candidato>(candidatos);
        copia.sort((a, b) -> Integer.compare(b.getVotos(), a.getVotos()));
        return copia;
    }
}
