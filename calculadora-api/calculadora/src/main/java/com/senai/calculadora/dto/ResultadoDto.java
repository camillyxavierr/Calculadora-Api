package com.senai.calculadora.dto;

public class ResultadoDto {

    private Integer numero1;
    private Integer numero2;
    private Integer resuldado;

    public ResultadoDto() {
    }

    public Integer getNumero1() {
        return numero1;
    }

    public void setNumero1(Integer numero1) {
        this.numero1 = numero1;
    }

    public Integer getNumero2() {
        return numero2;
    }

    public void setNumero2(Integer numero2) {
        this.numero2 = numero2;
    }

    public Integer getResuldado(double resultado) {
        return resuldado;
    }

    public void setResuldado(Integer resuldado) {
        this.resuldado = resuldado;
    }
}
