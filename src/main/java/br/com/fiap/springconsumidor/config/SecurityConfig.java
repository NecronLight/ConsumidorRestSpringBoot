package br.com.fiap.springconsumidor.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder; // <-- NOVO IMPORT
import org.springframework.security.web.SecurityFilterChain;
// ...

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    // Adicione um Bean para o PasswordEncoder (BCrypt)
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Configuração do filtro de segurança HTTP
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // Desabilita CSRF para APIs REST
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> auth
                        // GETs (Leitura) são permitidos para qualquer um (não autenticado)
                        .requestMatchers(HttpMethod.GET, "/api/reclamacoes/**").permitAll()

                        // POST, PUT e DELETE (Escrita/Modificação) exigem a ROLE_ADMIN (Autenticação)
                        .requestMatchers(HttpMethod.POST, "/api/reclamacoes").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, "/api/reclamacoes/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.DELETE, "/api/reclamacoes/**").hasRole("ADMIN")

                        // Qualquer outra requisição exige autenticação
                        .anyRequest().authenticated()
                )
                // Configura o uso de autenticação HTTP Basic
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }

    // Configuração de usuários em memória (injeta o PasswordEncoder)
    @Bean
    public UserDetailsService userDetailsService(PasswordEncoder passwordEncoder) {

        // A SENHA AGORA É ENCODIFICADA USANDO BCrypt

        // Usuário Administrador (com permissão para POST, PUT, DELETE)
        UserDetails admin = User.builder()
                .username("admin")
                // A senha será codificada pelo BCrypt
                .password(passwordEncoder.encode("passwordadmin"))
                .roles("ADMIN")
                .build();

        // Usuário Simples
        UserDetails user = User.builder()
                .username("user")
                .password(passwordEncoder.encode("passworduser"))
                .roles("USER")
                .build();

        return new InMemoryUserDetailsManager(admin, user);
    }
}