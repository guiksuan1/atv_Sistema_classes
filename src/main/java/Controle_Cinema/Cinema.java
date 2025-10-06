/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controle_Cinema;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author guilherme
 */
public class Cinema {
    private String nome;
    private String endereco;
    private List<Sala> salas; 
    private List<Filme> filmes;

    public Cinema(String nome) {
        this.nome = nome;
        this.salas = new ArrayList<>();
        this.filmes = new ArrayList<>();
    }
    
    public void adicionarSala(Sala sala) {
        this.salas.add(sala);
    }
    
    public void adicionarFilme(Filme filme) {
        this.filmes.add(filme);
    }

    public String getNome() {
        return nome;
    }
    
    public String getEndereco() {
        return nome;
    }

    public List<Sala> getSalas() {
        return salas;
    }

    public List<Filme> getFilmes() {
        return filmes;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }
}