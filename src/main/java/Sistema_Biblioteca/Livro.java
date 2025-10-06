/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Sistema_Biblioteca;

/**
 *
 * @author guilherme
 */
public class Livro {
    private String isbn;
    private String autores;

    public Livro(String isbn, String autores) {
        this.isbn = isbn;
        this.autores = autores;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getAutores() {
        return autores;
    }
    
    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public void setAutores(String autores) {
        this.autores = autores;
    }
}