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
public class Sala {
    private int numero;
    private int capacidade;
    private List<Sessao> sessoes; 

    public Sala(int numero, int capacidade) {
        this.numero = numero;
        this.capacidade = capacidade;
        this.sessoes = new ArrayList<>();
    }
    
    public void adicionarSessao(Sessao sessao) {
        this.sessoes.add(sessao);
    }

    public int getNumero() {
        return numero;
    }

    public int getCapacidade() {
        return capacidade;
    }

    public List<Sessao> getSessoes() {
        return sessoes;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public void setCapacidade(int capacidade) {
        this.capacidade = capacidade;
    }
    
    // Sem setter para sessoes (use adicionarSessao)
}