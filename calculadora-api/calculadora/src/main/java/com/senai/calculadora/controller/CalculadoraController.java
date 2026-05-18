package com.senai.calculadora.controller;

import com.senai.calculadora.dto.EntradaDto;
import com.senai.calculadora.dto.ResultadoDto;
import com.senai.calculadora.service.CalculadoraService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("calculadora")
public class CalculadoraController {

    final CalculadoraService service;


    public CalculadoraController(CalculadoraService service) {
        this.service = service;
    }

    //Adição: POST /calculadora/adicionar
    @PostMapping("/adicao")
    public ResponseEntity<ResultadoDto> adicionar(@RequestBody EntradaDto dados){
        ResultadoDto resposta = service.adicionar(dados);
        return ResponseEntity.ok().body(resposta);
    }

    //Subtração: POST /calculadora/subtrair
    @PostMapping("/subtrair")
    public ResponseEntity<ResultadoDto> subtrair(@RequestBody EntradaDto dados){
        ResultadoDto resposta = service.subtrair(dados);
        return ResponseEntity.ok().body(resposta);
    }

    //Multiplicação: POST /calculadora/multiplicar
    @PostMapping("/multiplicar")
    public  ResponseEntity<ResultadoDto> multiplicar(@RequestBody EntradaDto dados){
        ResultadoDto resposta = service.multiplicar(dados);
        return ResponseEntity.ok().body(resposta);
    }

    //Divisão: POST /calculadora/dividir (Garantir que a divisão por zero seja tratada corretamente)
    @PostMapping("/dividir")
    public ResponseEntity<Object> dividir(@RequestBody EntradaDto dados){

        if (dados.getNumero1() == 0 || dados.getNumero2() == 0){
            return ResponseEntity.badRequest().body("Não e possível dividir por zero!");
        }

        ResultadoDto resposta = service.dividir(dados);
        return ResponseEntity.ok(resposta);
    }


}
