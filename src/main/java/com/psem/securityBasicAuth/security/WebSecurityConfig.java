package com.psem.securityBasicAuth.security;
import com.psem.securityBasicAuth.model.AppRole;
import com.psem.securityBasicAuth.model.Role;
import com.psem.securityBasicAuth.model.User;
import com.psem.securityBasicAuth.repository.RoleRepository;
import com.psem.securityBasicAuth.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;
import java.util.Set;

@Configuration
@EnableWebSecurity
// enable authorization
@EnableMethodSecurity
public class WebSecurityConfig {

    @Autowired
    private UserDetailsService userDetailsService;

    @Value("${frontend.url}")
    String frontEndUrl;

    @Bean
    // create passwordEncoder object
    // use BCryptPasswordEncoder algorithm, which automatically uses salting
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }


    // set CorsConfigurationSource to prevent from CORS issue
    @Bean
    public CorsConfigurationSource corsConfigurationSource(){
        CorsConfiguration configuration = new CorsConfiguration();
        configuration.setAllowedOrigins(Arrays.asList(frontEndUrl));
        configuration.setAllowedMethods(Arrays.asList("GET", "POST"));
        configuration.addAllowedHeader("*");
        configuration.setAllowCredentials(true);
        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", configuration);
        return source;
    }

    // setup security filter chain.
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable())
                .cors(c -> c.configurationSource(corsConfigurationSource()))
                .sessionManagement(session ->
                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authorizeHttpRequests(request ->
                                        request.requestMatchers("/h2-console/**").permitAll()
                                                .requestMatchers("/api/auth/signout").permitAll()
                                                .anyRequest().authenticated())
                .httpBasic(c -> c.authenticationEntryPoint(
                        (request, response, authException) ->
                                response.sendError(HttpStatus.UNAUTHORIZED.value(), HttpStatus.UNAUTHORIZED.getReasonPhrase())));



        // Allow h2-console frames
        http.headers(headers -> headers.frameOptions(frameOptions ->
                frameOptions.sameOrigin()));

        return http.build();
    }

    // create DaoAuthenticationProvider to lookup for UserDetails from UserDetailsServiceImpl
    // and validate password with PasswordEncoder.
    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authenticationProvider = new DaoAuthenticationProvider(userDetailsService);
        authenticationProvider.setPasswordEncoder(passwordEncoder());
        return authenticationProvider;
    }


    @Bean
    public CommandLineRunner initData(RoleRepository roleRepository, UserRepository userRepository, PasswordEncoder passwordEncoder) {
        return args -> {

            // initializing
            // get Role object by roleName or create new and only then get it, if it doesn't exist.
            Role userRole = roleRepository.findByRoleName(AppRole.ROLE_USER)
                    .orElseGet(() -> {
                        Role newUserRole = new Role(AppRole.ROLE_USER);
                        return roleRepository.save(newUserRole);
                    });

            Role adminRole = roleRepository.findByRoleName(AppRole.ROLE_ADMIN)
                    .orElseGet(() -> {
                        Role newUserRole = new Role(AppRole.ROLE_ADMIN);
                        return roleRepository.save(newUserRole);
                    });

            // create sets of user roles, since user accepts set of roles.
            Set<Role> userRoles = Set.of(userRole);
            Set<Role> adminRoles = Set.of(adminRole);

            // Create user if it doesn't exist
            if (!userRepository.existsByUsername("user")) {
                User user = new User("user", passwordEncoder.encode("userPass"));
                userRepository.save(user);
            }

            if (!userRepository.existsByUsername("admin")) {
                User admin = new User("admin", passwordEncoder.encode("adminPass"));
                userRepository.save(admin);
            }

            userRepository.findByUsername("user").ifPresent(user -> {
                user.setRoles(userRoles);
                userRepository.save(user);
            });

            userRepository.findByUsername("admin").ifPresent(admin -> {
                admin.setRoles(adminRoles);
                userRepository.save(admin);
            });
        };
    }



}
