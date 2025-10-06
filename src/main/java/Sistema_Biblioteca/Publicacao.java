/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Sistema_Biblioteca;
import java.util.Date;

/**
 *
 * @author guilherme
 */
public abstract class Publicacao {

    private String cota;
    private String titulo;
    private Date dataPublicacao;
    private AreaDoConhecimento area;

    public Publicacao(String cota, String titulo, AreaDoConhecimento area) {
        this.cota = cota;
        this.titulo = titulo;
        this.area = area;
    }

    public abstract String getTipoPublicacao();

    public String getCota() {
        return cota;
    }

    public String getTitulo() {
        return titulo;
    }

    public Date getDataPublicacao() {
        return dataPublicacao;
    }

    public AreaDoConhecimento getArea() {
        return area;
    }

    public void setCota(String cota) {
        this.cota = cota;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setArea(AreaDoConhecimento area) {
        this.area = area;
    }

    public void setDataPublicacao(Date dataPublicacao) {
        this.dataPublicacao = dataPublicacao;
    }
}
