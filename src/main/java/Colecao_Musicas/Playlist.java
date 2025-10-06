/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Colecao_Musicas;
import java.util.Date;
/**
 *
 * @author guilherme
 */
public class Playlist {
    private String nomeCriador;
    private String titulo;
    private Date dataCriacao;
    private String dupla;
    private boolean coletanea;

    private String musicas;
    private String artistasColetanea;

    public Playlist(String nomeCriador, String titulo, Date dataCriacao, String dupla, boolean coletanea) {
        this.nomeCriador = nomeCriador;
        this.titulo = titulo;
        this.dataCriacao = dataCriacao;
        this.dupla = dupla;
        this.coletanea = coletanea;
        
        this.musicas = "";
        this.artistasColetanea = "";
    }

    public String getNomeCriador() {
        return nomeCriador;
    }

    public String getTitulo() {
        return titulo;
    }

    public Date getDataCriacao() {
        return dataCriacao;
    }

    public String getDupla() {
        return dupla;
    }

    public boolean isColetanea() {
        return coletanea;
    }
    
    public String getMusicas() {
        return musicas;
    }

    public String getArtistasColetanea() {
        return artistasColetanea;
    }

    public void setNomeCriador(String nomeCriador) {
        this.nomeCriador = nomeCriador;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setDataCriacao(Date dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public void setDupla(String dupla) {
        this.dupla = dupla;
    }

    public void setColetanea(boolean coletanea) {
        this.coletanea = coletanea;
    }
    
    public void setMusicas(String musicas) {
        this.musicas = musicas;
    }

    public void setArtistasColetanea(String artistasColetanea) {
        this.artistasColetanea = artistasColetanea;
    }
}
