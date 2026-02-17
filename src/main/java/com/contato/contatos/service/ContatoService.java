package com.contato.contatos.service;

import com.contato.contatos.model.Contato;
import com.contato.contatos.repository.ContatoRepository;
import org.springframework.stereotype.Service;

import java.sql.SQLException;
import java.util.List;

@Service
public class ContatoService {

    private ContatoRepository contatoRepository;

    public ContatoService(ContatoRepository contatoRepository){
        this.contatoRepository=contatoRepository;
    }

    public Contato criarContato(Contato contato) throws SQLException {
        return contatoRepository.criarContato(contato);
    }


    public List<Contato> listarContatos()throws SQLException{
        return contatoRepository.listarContatos();
    }

    public Contato atualizarContato(Contato contato, int id)throws SQLException{
        contato.setId(id);
        contatoRepository.atualizarContato(contato);

        return contato;
    }

    public void deletarContatoPorId(int id)throws SQLException{
        contatoRepository.deletarPorId(id);
    }
}
