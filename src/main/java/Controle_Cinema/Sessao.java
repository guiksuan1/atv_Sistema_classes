/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controle_Cinema;
import java.util.Date;

/**
 *
 * @author guilherme
 */
public class Sessao {
    private Date data;
    private String horario;
    private Filme filme;
    private Sala sala;
    private Funcionario responsavel;

    public Sessao(Date data, String horario, Filme filme, Sala sala, Funcionario responsavel) {
        this.data = data;
        this.horario = horario;
        this.filme = filme;
        this.sala = sala;
        this.responsavel = responsavel;
    }

    public Date getData() {
        return data;
    }

    public String getHorario() {
        return horario;
    }

    public Filme getFilme() {
        return filme;
    }

    public Sala getSala() {
        return sala;
    }
    
    public Funcionario getResponsavel() {
        return responsavel;
    }

    public void setData(Date data) {
        this.data = data;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public void setFilme(Filme filme) {
        this.filme = filme;
    }

    public void setSala(Sala sala) {
        this.sala = sala;
    }
    
    public void setResponsavel(Funcionario responsavel) {
        this.responsavel = responsavel;
    }
}