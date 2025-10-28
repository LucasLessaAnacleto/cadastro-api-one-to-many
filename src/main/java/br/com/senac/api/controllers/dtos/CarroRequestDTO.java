package br.com.senac.api.controllers.dtos;

public class CarroRequestDTO {
    private Long marca_id;

    private String modelo;

    public Long getMarca_id() {
        return marca_id;
    }

    public void setMarca_id(Long marca_id) {
        this.marca_id = marca_id;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getMadelo() {
        return modelo;
    }
}
