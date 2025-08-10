package com.alura.forumhub.controller;

import com.alura.forumhub.dto.LoginDTO;
import com.alura.forumhub.dto.TokenDTO;
import com.alura.forumhub.dto.UsuarioDTO;
import com.alura.forumhub.model.Usuario;
import com.alura.forumhub.security.JwtService;
import com.alura.forumhub.service.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {
    
    private final AuthenticationManager authenticationManager;
    private final UsuarioService usuarioService;
    private final JwtService jwtService;
    
    @PostMapping("/login")
    public ResponseEntity<TokenDTO> login(@Valid @RequestBody LoginDTO loginDTO) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginDTO.getLogin(), loginDTO.getSenha())
        );
        
        Usuario usuario = usuarioService.buscarPorLogin(loginDTO.getLogin());
        String token = jwtService.generateToken(usuario);
        
        return ResponseEntity.ok(new TokenDTO(token));
    }
    
    @PostMapping("/register")
    public ResponseEntity<Usuario> register(@Valid @RequestBody UsuarioDTO usuarioDTO) {
        Usuario usuario = usuarioService.criarUsuario(usuarioDTO);
        return ResponseEntity.ok(usuario);
    }
}
