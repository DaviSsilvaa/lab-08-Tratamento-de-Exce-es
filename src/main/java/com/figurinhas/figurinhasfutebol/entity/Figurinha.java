package com.figurinhas.figurinhasfutebol.entity;
import jakarta.persistence.*;
import java.util.List;


@Entity
public class Figurinha {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nomeJogador;

    @Column(nullable = false)
    private Long idSelecao;

    @Column(nullable = false)
    private String nomeSelecao;

    @Column(nullable = false)
    private String codigo;

    @Column(nullable = false)
    private String item;

    @ManyToMany(mappedBy = "figurinhas")
    private List<Album> albums;

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNomeJogador() {
        return nomeJogador;
    }

    public void setNomeJogador(String nomeJogador) {
        this.nomeJogador = nomeJogador;
    }

    public Long getIdSelecao() {
        return idSelecao;
    }

    public void setIdSelecao(Long idSelecao) {
        this.idSelecao = idSelecao;
    }

    public String getNomeSelecao() {
        return nomeSelecao;
    }

    public void setNomeSelecao(String nomeSelecao) {
        this.nomeSelecao = nomeSelecao;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public List<Album> getAlbums() {
        return albums;
    }

    public void setAlbums(List<Album> albums) {
        this.albums = albums;
    }
}
