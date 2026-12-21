package com.example.hms.config;
import com.example.hms.repository.UserRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import java.io.IOException;
@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    private final JwtService jwt;
    private final UserRepository users;
    public JwtAuthenticationFilter(JwtService jwt, UserRepository users) { this.jwt=jwt;this.users=users; }
    @Override protected void doFilterInternal(HttpServletRequest req, HttpServletResponse res, FilterChain chain) throws ServletException, IOException {
        String header=req.getHeader("Authorization");
        if (header!=null && header.startsWith("Bearer ") && SecurityContextHolder.getContext().getAuthentication()==null) {
            String token=header.substring(7);
            try {
                String email=jwt.extractUsername(token);
                users.findByEmailIgnoreCase(email).filter(u->u.isActive() && jwt.isTokenValid(token,u.getEmail())).ifPresent(u->{
                    var authorities=u.getRoles().stream().map(r->new SimpleGrantedAuthority("ROLE_"+r.getName().name())).toList();
                    var auth=new UsernamePasswordAuthenticationToken(u.getEmail(),null,authorities);
                    SecurityContextHolder.getContext().setAuthentication(auth);
                });
            } catch (io.jsonwebtoken.JwtException | IllegalArgumentException ignored) { /* unauthorized below */ }
        }
        chain.doFilter(req,res);
    }
}
