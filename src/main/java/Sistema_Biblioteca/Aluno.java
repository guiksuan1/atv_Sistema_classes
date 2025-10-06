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
public class Aluno {

    private String nome;
    private String matricula;
    private List<Emprestimo> emprestimos;

    public Aluno(String nome, String matricula) {
        this.nome = nome;
        this.matricula = matricula;
        this.emprestimos = new ArrayList<>();
    }

    public boolean podeEmprestar() {
        return this.emprestimos.size() < 3;
    }

    public void adicionarEmprestimo(Emprestimo emprestimo) throws Exception {
        if (podeEmprestar()) {
            this.emprestimos.add(emprestimo);
        } else {
            throw new Exception("Limite de 3 empréstimos atingido.");
        }
    }

    public String getNome() {
        return nome;
    }
    
    public String getMatricula() {
        return matricula;
    }    

    public List<Emprestimo> getEmprestimos() {
        return emprestimos;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
    
    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }   
}
