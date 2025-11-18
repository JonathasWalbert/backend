package com.alanacloset.Alana.closet.infrastructure.services.Security;

import com.alanacloset.Alana.closet.infrastructure.DTO.Security.TokenJWT_DTO;
import com.alanacloset.Alana.closet.infrastructure.DTO.Users.Login_DTO;
import com.alanacloset.Alana.closet.infrastructure.DTO.Users.Register_DTO;
import com.alanacloset.Alana.closet.infrastructure.DTO.Users.ResponseLogin_DTO;
import com.alanacloset.Alana.closet.infrastructure.DTO.Users.UserResponse_DTO;
import com.alanacloset.Alana.closet.infrastructure.Security.TokenService;
import com.alanacloset.Alana.closet.infrastructure.entitys.Users.Role;
import com.alanacloset.Alana.closet.infrastructure.entitys.Users.Users;
import com.alanacloset.Alana.closet.infrastructure.exception.ValidacaoException;
import com.alanacloset.Alana.closet.infrastructure.repository.Users.UserRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.RequestBody;

@Service
public class AuthenticationService {

    @Autowired
    private TokenService tokenService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Transactional
    public ResponseEntity register(Register_DTO data) {
        if (userRepository.findByEmail(data.email()).isPresent()) {
            return ResponseEntity.badRequest().body("Email ja registrado");
        }

        Users user = new Users();

        user.setName(data.name());
        user.setLastname(data.lastname());
        user.setEmail(data.email());
        user.setPassword(passwordEncoder.encode(data.password()));
        user.setRole(Role.USER);

        userRepository.save(user);

        var token = tokenService.generateToken(user);

        return ResponseEntity.ok(new TokenJWT_DTO(token));
    }

    @Transactional
    public ResponseEntity registerAdmin(Register_DTO data) {
        if (userRepository.findByEmail(data.email()).isPresent()) {
            return ResponseEntity.badRequest().body("Email ja registrado");
        }

        Users user = new Users();

        user.setName(data.name());
        user.setLastname(data.lastname());
        user.setEmail(data.email());
        user.setPassword(passwordEncoder.encode(data.password()));
        user.setRole(Role.ADMIN);

        userRepository.save(user);

        var token = tokenService.generateToken(user);

        return ResponseEntity.ok(new TokenJWT_DTO(token));
    }

    @Transactional
    public ResponseEntity login(@RequestBody @Valid Login_DTO data){
        var user = userRepository.findByEmail(data.email())
                .orElseThrow(() -> new ValidacaoException("Usuario nao encontrado"));

        if(!passwordEncoder.matches(data.password(), user.getPassword())){
            throw new ValidacaoException("Senha incorreta");
        }

        var usuarioLogado = new UserResponse_DTO(
                user.getId(),
                user.getName(),
                user.getLastname(),
                user.getEmail(),
                user.getRole().name()
        );


        var token = tokenService.generateToken(user);

        return ResponseEntity.ok(new ResponseLogin_DTO(token, usuarioLogado));
    }

}
