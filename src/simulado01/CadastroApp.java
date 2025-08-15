package simulado01;

import java.time.LocalDateTime;

public class CadastroApp {
    public static void main(String[] args) {
        // Criando músicas
        Musica m1 = new Musica( 01,  " Romântico",  " Henrique e Juliano",  303,  " Sertanejo");
        Musica m2 = new Musica( 02,  " Na Maldade",  " Simone Morena",  312,  " Arrocha");
        Musica m3 = new Musica( 03,  " Time in a Bottle",  " Jim Croce",  228,  " Folk");

        // Criando a playlist
        Playlist playlist = new Playlist(01, "As Boa", false, 3, 840, LocalDateTime.now());

        // Adicionando músicas
        playlist.adicionarMusica(m1);
        playlist.adicionarMusica(m2);
        playlist.adicionarMusica(m3);

        // Imprimindo relatório
        System.out.println("\n========== RELATÓRIO DA PLAYLIST ==========");
        System.out.println("Id: " + playlist.id);
        System.out.println("Nome: " + playlist.nome);
        System.out.println("Pública: " + (playlist.publica ? "Sim" : "Não"));
        System.out.println("Total de Músicas: " + playlist.totalMusicas);
        System.out.println("Duração Total: " + playlist.duracaoTotalSeg + " segundos");
        System.out.println("Data de Criação: " + playlist.dataCriacao);
        System.out.println("=============== MÚSICAS ====================");
        
        for (Musica musica : playlist.musicas) {
            System.out.println("\n Id" + musica.id);
            System.out.println("\n Titulo" + musica.titulo );
            System.out.println("\n Artista" + musica.artista);
            System.out.println("\n Genero" + musica.genero);
            System.out.println("\n Duração em Segundos\n" + musica.duracaoSeg );
        }
    }
}
