package com.senai.calculadora.service;

import com.senai.calculadora.dto.EntradaDto;
import com.senai.calculadora.dto.ResultadoDto;
import org.springframework.stereotype.Service;

@Service
public class CalculadoraService {

    public ResultadoDto adicionar(EntradaDto dados){

        ResultadoDto resuldadoDto = new ResultadoDto();

        resuldadoDto.setNumero1(dados.getNumero1());;
        resuldadoDto.setNumero2(dados.getNumero2());
        resuldadoDto.setResuldado(dados.getNumero1()+ dados.getNumero2());

        return (resuldadoDto);

    }

    public ResultadoDto subtrair(EntradaDto dados){

        ResultadoDto resultadoDto = new ResultadoDto();

        resultadoDto.setNumero1(dados.getNumero1());
        resultadoDto.setNumero2(dados.getNumero2());
        resultadoDto.setResuldado(dados.getNumero1()- dados.getNumero2());

        return (resultadoDto);

    }

    public ResultadoDto multiplicar(EntradaDto dados){

        ResultadoDto resultadoDto = new ResultadoDto();

        resultadoDto.setNumero1(dados.getNumero1());
        resultadoDto.setNumero2(dados.getNumero2());
        resultadoDto.setResuldado(dados.getNumero1()* dados.getNumero2());

        return (resultadoDto);
    }

    public ResultadoDto dividir(EntradaDto dados){
        ResultadoDto resultadoDto = new ResultadoDto();

        if (dados.getNumero1() == 0 || dados.getNumero2() == 0){
            throw new IllegalArgumentException("Não e possível dividir por zero!");
        }

        resultadoDto.setNumero1(dados.getNumero1());
        resultadoDto.setNumero2(dados.getNumero2());
        resultadoDto.setResuldado(dados.getNumero1()/ dados.getNumero2());

        return resultadoDto;
    }
}
