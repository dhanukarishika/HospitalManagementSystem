package com.example.hms.service;
import com.example.hms.config.JwtService;
import com.example.hms.dto.*;
import com.example.hms.entity.*;
import com.example.hms.repository.*;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import java.util.Locale;
@Service
public class AuthService {
    private final UserRepository users;
    private final RoleRepository roles;
    private final PasswordEncoder encoder;
    private final JwtService jwt;
    public AuthService(UserRepository users,RoleRepository roles,PasswordEncoder encoder,JwtService jwt) {
        this.users=users;this.roles=roles;this.encoder=encoder;this.jwt=jwt;
    }
    @Transactional public String registerUser(RegisterRequest request) {
        String email=request.email().trim().toLowerCase(Locale.ROOT);
        if(users.existsByEmailIgnoreCase(email)) throw new ResponseStatusException(HttpStatus.CONFLICT,"Email already registered");
        Role role=roles.findByName(RoleName.USER).orElseGet(()->{
            Role r=new Role();r.setName(RoleName.USER);return roles.save(r);
        });
        User u=new User();u.setFullName(request.name().trim());u.setEmail(email);u.setPasswordHash(encoder.encode(request.password()));u.getRoles().add(role);
        users.save(u);
        return "User registered successfully";
    }
    @Transactional(readOnly=true) public AuthResponse loginUser(AuthRequest request) {
        var u=users.findByEmailIgnoreCase(request.email().trim()).filter(User::isActive)
            .orElseThrow(()->new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Invalid credentials"));
        if(!encoder.matches(request.password(),u.getPasswordHash())) throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"Invalid credentials");
        return new AuthResponse(jwt.generateToken(u.getEmail()),"Login successful");
    }
}
