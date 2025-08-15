package simulado01;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class Playlist {
    int id;
    String nome;
    boolean publica;
    int totalMusicas = 0;
    int duracaoTotalSeg = 0;
    LocalDateTime dataCriacao = LocalDateTime.now();
    ArrayList<Musica> musicas = new ArrayList<>();

    public Playlist() {}

    public Playlist(int id, String nome, boolean publica,int totalMusicas, int duracaoTotalSeg, LocalDateTime dataCriacao) {
        this.id = id;
        this.nome = nome;
        this.publica = publica;
    }

    public void adicionarMusica(Musica musica) {
        musicas.add(musica);
        totalMusicas++;
        duracaoTotalSeg += musica.duracaoSeg; // acesso direto ao atributo da música
    }
}
