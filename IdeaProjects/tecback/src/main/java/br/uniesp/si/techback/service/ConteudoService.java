package br.uniesp.si.techback.service;

import br.uniesp.si.techback.exception.EntidadeNaoEncontradaException;
import br.uniesp.si.techback.model.Conteudo;
import br.uniesp.si.techback.repository.ConteudoRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class ConteudoService {
    private final ConteudoRepository conteudoRepository;

    public List<Conteudo> listar (){
        return conteudoRepository.findAll();
    }
    public Conteudo buscarPorId(UUID id){
        return conteudoRepository.findById(id)
                .orElseThrow(() -> new EntidadeNaoEncontradaException("Conteúdo não contrado com o ID: " + id));
    }
    @Transactional
    public Conteudo salvar(Conteudo conteudo){
        return conteudoRepository.save(conteudo);
    }
    @@Transactional
    public Conteudo atualizar(UUID id, Conteudo conteudo) {
        if (!conteudoRepository.existsById(id)) {
            throw new EntidadeNaoEncontradaException("Conteúdo não encontrado com o ID: " + id);
        }
        conteudo.setId(id);
        return conteudoRepository.save(conteudo);
    }
    @Transactional
    public void excluir(UUID id){
        if (!conteudoRepository.existsById(id)){
            throw new EntidadeNaoEncontradaException("Conteúdo não encontrado com o ID: " + id);
        }
        conteudoRepository.deleteById(id);
    }








}
