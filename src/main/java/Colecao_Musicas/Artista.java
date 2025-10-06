/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Colecao_Musicas;

/**
 *
 * @author guilherme
 */
public class Artista {
    private String Nome_Criador;

    public Artista(String Nome_Criador) {
        this.Nome_Criador = Nome_Criador;
    }

    public String getNome_Criador() {
        return Nome_Criador;
    }

    public void setNome_Criador(String Nome_Criador) {
        this.Nome_Criador = Nome_Criador;
    }
}