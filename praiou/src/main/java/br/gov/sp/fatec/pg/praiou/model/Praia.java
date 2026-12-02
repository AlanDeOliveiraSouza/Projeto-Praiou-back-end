package br.gov.sp.fatec.pg.praiou.model;

public class Praia {
    private Integer id;
    private String nome;
    private String siglaCidade;
    private String imagem;
    private Double latitude;
    private Double longitude;

    public Praia() {
    }

    public Praia(Integer id, String nome, String siglaCidade, String imagem, Double latitude, Double longitude) {
        this.id = id;
        this.nome = nome;
        this.siglaCidade = siglaCidade;
        this.imagem = imagem;
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSiglaCidade() {
        return siglaCidade;
    }

    public void setSiglaCidade(String siglaCidade) {
        this.siglaCidade = siglaCidade;
    }

    public String getImagem() {
        return imagem;
    }

    public void setImagem(String imagem) {
        this.imagem = imagem;
    }

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

}
