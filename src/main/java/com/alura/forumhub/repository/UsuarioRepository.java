package com.alura.forumhub.repository;

import com.alura.forumhub.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    
    Optional<Usuario> findByLogin(String login);
    
    Optional<Usuario> findByEmail(String email);
    
    @Query("SELECT u FROM Usuario u WHERE u.login = :login AND u.ativo = true")
    Optional<Usuario> findByLoginAndAtivoTrue(@Param("login") String login);
    
    boolean existsByLogin(String login);
    
    boolean existsByEmail(String email);
}
