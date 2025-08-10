package com.alura.forumhub.repository;

import com.alura.forumhub.model.StatusTopico;
import com.alura.forumhub.model.Topico;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TopicoRepository extends JpaRepository<Topico, Long> {
    
    @Query("SELECT t FROM Topico t WHERE t.ativo = true")
    Page<Topico> findAllAtivos(Pageable pageable);
    
    @Query("SELECT t FROM Topico t WHERE t.id = :id AND t.ativo = true")
    Optional<Topico> findByIdAndAtivoTrue(@Param("id") Long id);
    
    @Query("SELECT t FROM Topico t WHERE t.curso = :curso AND t.ativo = true")
    Page<Topico> findByCurso(@Param("curso") String curso, Pageable pageable);
    
    @Query("SELECT t FROM Topico t WHERE t.autor.id = :autorId AND t.ativo = true")
    Page<Topico> findByAutorId(@Param("autorId") Long autorId, Pageable pageable);
    
    @Query("SELECT t FROM Topico t WHERE t.status = :status AND t.ativo = true")
    Page<Topico> findByStatus(@Param("status") StatusTopico status, Pageable pageable);
    
    @Query("SELECT t FROM Topico t WHERE t.ativo = true AND " +
           "(:curso IS NULL OR t.curso = :curso) AND " +
           "(:status IS NULL OR t.status = :status) AND " +
           "(:autorId IS NULL OR t.autor.id = :autorId)")
    Page<Topico> findByFiltros(@Param("curso") String curso, 
                               @Param("status") StatusTopico status, 
                               @Param("autorId") Long autorId, 
                               Pageable pageable);
    
    @Query("SELECT COUNT(t) > 0 FROM Topico t WHERE t.titulo = :titulo AND t.mensagem = :mensagem AND t.ativo = true")
    boolean existsByTituloAndMensagem(@Param("titulo") String titulo, @Param("mensagem") String mensagem);
    
    @Query("SELECT DISTINCT t.curso FROM Topico t WHERE t.ativo = true ORDER BY t.curso")
    List<String> findAllCursos();
}
