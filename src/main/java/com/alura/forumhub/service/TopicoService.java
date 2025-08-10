package com.alura.forumhub.service;

import com.alura.forumhub.dto.TopicoDTO;
import com.alura.forumhub.dto.TopicoResponseDTO;
import com.alura.forumhub.model.StatusTopico;
import com.alura.forumhub.model.Topico;
import com.alura.forumhub.model.Usuario;
import com.alura.forumhub.repository.TopicoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TopicoService {
    
    private final TopicoRepository topicoRepository;
    private final UsuarioService usuarioService;
    
    @Transactional
    public TopicoResponseDTO criarTopico(TopicoDTO topicoDTO, String loginAutor) {
        Usuario autor = usuarioService.buscarPorLogin(loginAutor);
        
        if (topicoRepository.existsByTituloAndMensagem(topicoDTO.getTitulo(), topicoDTO.getMensagem())) {
            throw new RuntimeException("Já existe um tópico com este título e mensagem");
        }
        
        Topico topico = new Topico();
        topico.setTitulo(topicoDTO.getTitulo());
        topico.setMensagem(topicoDTO.getMensagem());
        topico.setCurso(topicoDTO.getCurso());
        topico.setStatus(topicoDTO.getStatus() != null ? topicoDTO.getStatus() : StatusTopico.ABERTO);
        topico.setAutor(autor);
        
        Topico topicoSalvo = topicoRepository.save(topico);
        return converterParaDTO(topicoSalvo);
    }
    
    public Page<TopicoResponseDTO> listarTopicos(Pageable pageable) {
        Page<Topico> topicos = topicoRepository.findAllAtivos(pageable);
        return topicos.map(this::converterParaDTO);
    }
    
    public Page<TopicoResponseDTO> listarTopicosPorFiltros(String curso, StatusTopico status, Long autorId, Pageable pageable) {
        Page<Topico> topicos = topicoRepository.findByFiltros(curso, status, autorId, pageable);
        return topicos.map(this::converterParaDTO);
    }
    
    public TopicoResponseDTO buscarPorId(Long id) {
        Topico topico = topicoRepository.findByIdAndAtivoTrue(id)
                .orElseThrow(() -> new RuntimeException("Tópico não encontrado com ID: " + id));
        return converterParaDTO(topico);
    }
    
    @Transactional
    public TopicoResponseDTO atualizarTopico(Long id, TopicoDTO topicoDTO, String loginAutor) {
        Topico topico = topicoRepository.findByIdAndAtivoTrue(id)
                .orElseThrow(() -> new RuntimeException("Tópico não encontrado com ID: " + id));
        
        if (!topico.getAutor().getLogin().equals(loginAutor)) {
            throw new RuntimeException("Apenas o autor pode atualizar o tópico");
        }
        
        topico.setTitulo(topicoDTO.getTitulo());
        topico.setMensagem(topicoDTO.getMensagem());
        topico.setCurso(topicoDTO.getCurso());
        topico.setStatus(topicoDTO.getStatus());
        
        Topico topicoAtualizado = topicoRepository.save(topico);
        return converterParaDTO(topicoAtualizado);
    }
    
    @Transactional
    public void deletarTopico(Long id, String loginAutor) {
        Topico topico = topicoRepository.findByIdAndAtivoTrue(id)
                .orElseThrow(() -> new RuntimeException("Tópico não encontrado com ID: " + id));
        
        if (!topico.getAutor().getLogin().equals(loginAutor)) {
            throw new RuntimeException("Apenas o autor pode deletar o tópico");
        }
        
        topico.setAtivo(false);
        topicoRepository.save(topico);
    }
    
    public List<String> listarCursos() {
        return topicoRepository.findAllCursos();
    }
    
    private TopicoResponseDTO converterParaDTO(Topico topico) {
        TopicoResponseDTO dto = new TopicoResponseDTO();
        dto.setId(topico.getId());
        dto.setTitulo(topico.getTitulo());
        dto.setMensagem(topico.getMensagem());
        dto.setDataCriacao(topico.getDataCriacao());
        dto.setDataAtualizacao(topico.getDataAtualizacao());
        dto.setStatus(topico.getStatus());
        dto.setCurso(topico.getCurso());
        dto.setAutorNome(topico.getAutor().getNome());
        dto.setAutorLogin(topico.getAutor().getLogin());
        return dto;
    }
}
