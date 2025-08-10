package com.alura.forumhub.controller;

import com.alura.forumhub.dto.TopicoDTO;
import com.alura.forumhub.dto.TopicoResponseDTO;
import com.alura.forumhub.model.StatusTopico;
import com.alura.forumhub.service.TopicoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/topicos")
@RequiredArgsConstructor
public class TopicoController {
    
    private final TopicoService topicoService;
    
    @GetMapping
    public ResponseEntity<Page<TopicoResponseDTO>> listarTopicos(
            @PageableDefault(size = 10, sort = "dataCriacao") Pageable pageable,
            @RequestParam(required = false) String curso,
            @RequestParam(required = false) StatusTopico status,
            @RequestParam(required = false) Long autorId) {
        
        if (curso != null || status != null || autorId != null) {
            Page<TopicoResponseDTO> topicos = topicoService.listarTopicosPorFiltros(curso, status, autorId, pageable);
            return ResponseEntity.ok(topicos);
        }
        
        Page<TopicoResponseDTO> topicos = topicoService.listarTopicos(pageable);
        return ResponseEntity.ok(topicos);
    }
    
    @GetMapping("/cursos")
    public ResponseEntity<List<String>> listarCursos() {
        List<String> cursos = topicoService.listarCursos();
        return ResponseEntity.ok(cursos);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<TopicoResponseDTO> buscarTopico(@PathVariable Long id) {
        TopicoResponseDTO topico = topicoService.buscarPorId(id);
        return ResponseEntity.ok(topico);
    }
    
    @PostMapping
    public ResponseEntity<TopicoResponseDTO> criarTopico(
            @Valid @RequestBody TopicoDTO topicoDTO,
            Authentication authentication) {
        String loginAutor = authentication.getName();
        TopicoResponseDTO topico = topicoService.criarTopico(topicoDTO, loginAutor);
        return ResponseEntity.ok(topico);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<TopicoResponseDTO> atualizarTopico(
            @PathVariable Long id,
            @Valid @RequestBody TopicoDTO topicoDTO,
            Authentication authentication) {
        String loginAutor = authentication.getName();
        TopicoResponseDTO topico = topicoService.atualizarTopico(id, topicoDTO, loginAutor);
        return ResponseEntity.ok(topico);
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarTopico(
            @PathVariable Long id,
            Authentication authentication) {
        String loginAutor = authentication.getName();
        topicoService.deletarTopico(id, loginAutor);
        return ResponseEntity.noContent().build();
    }
}
