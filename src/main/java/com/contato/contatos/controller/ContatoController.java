package com.contato.contatos.controller;

import com.contato.contatos.model.Contato;
import com.contato.contatos.service.ContatoService;
import org.springframework.web.bind.annotation.*;

import java.sql.SQLException;
import java.util.List;

@RestController
@RequestMapping("/contato")
public class ContatoController {

    private ContatoService contatoService;

    public ContatoController(ContatoService contatoService){
        this.contatoService=contatoService;
    }

    @PostMapping
    public Contato criarContato(
            @RequestBody Contato contato
    ){
        try {
            return contatoService.criarContato(contato);
        } catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

    @GetMapping
    public List<Contato> listarContatos(
    ){
        try {
            return contatoService.listarContatos();
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

    @PutMapping ("/{id}")
    public Contato atualizarContato(
            @PathVariable int id,
            @RequestBody Contato contato
    ){
        try {
            return contatoService.atualizarContato(contato, id);
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

    @DeleteMapping ("/{id}")
    public void deletarContatoPorId(
            @PathVariable int id
    ){
        try {
            contatoService.deletarContatoPorId(id);
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
    }

}
