/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Sistema_Biblioteca;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author guilherme
 */
public class Biblioteca {

    private String nome;
    private String endereco;
    private List<Aluno> alunos;
    private List<Publicacao> publicacoes;
    private List<AreaDoConhecimento> areas;
    private List<Emprestimo> emprestimosAtivos;

    public Biblioteca(String nome, String endereco) {
        this.nome = nome;
        this.nome = endereco;
        this.alunos = new ArrayList<>();
        this.publicacoes = new ArrayList<>();
        this.areas = new ArrayList<>();
        this.emprestimosAtivos = new ArrayList<>();
    }

    public void adicionarAluno(Aluno aluno) {
        this.alunos.add(aluno);
    }

    public void adicionarPublicacao(Publicacao publicacao) {
        this.publicacoes.add(publicacao);
    }

    public void adicionarArea(AreaDoConhecimento area) {
        this.areas.add(area);
    }

    public void registrarEmprestimo(Emprestimo emprestimo) {
        this.emprestimosAtivos.add(emprestimo);
    }

    public String getNome() {
        return nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public List<Aluno> getAlunos() {
        return alunos;
    }

    public List<Publicacao> getPublicacoes() {
        return publicacoes;
    }

    public List<AreaDoConhecimento> getAreas() {
        return areas;
    }

    public List<Emprestimo> getEmprestimosAtivos() {
        return emprestimosAtivos;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }
}
