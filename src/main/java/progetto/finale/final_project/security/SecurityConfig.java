package progetto.finale.final_project.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    

    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests( requests -> requests.requestMatchers("/create").hasAuthority("ADMIN")
        .requestMatchers("/css/**", "/img/**","/api/**").permitAll()
        .requestMatchers("/*/detail").hasAnyAuthority("USER","ADMIN")
        .requestMatchers("/brand/*/detail").hasAnyAuthority("USER","ADMIN")
        .requestMatchers("/brand/*/*").hasAuthority("ADMIN")
        .requestMatchers("/extra/*/*").hasAuthority("ADMIN")
    .requestMatchers("/create").hasAuthority("ADMIN")
    .requestMatchers("/*/*").hasAuthority("ADMIN")
    .requestMatchers("/**").authenticated()).formLogin(Customizer.withDefaults()).logout(Customizer.withDefaults());
        return http.build();
    }

    // sostituito PasswordEncoderFactories.createDelegatingPasswordEncoder()
    // con BCryptPasswordEncoder()
    @Bean
    PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder(10);
    }

    @Bean
    DatabaseUserDetailsService userDetailsService(){
        return new DatabaseUserDetailsService();
    }

    @Bean
    DaoAuthenticationProvider authenticationProvider(){
        DaoAuthenticationProvider authprovider = new DaoAuthenticationProvider();
        
        authprovider.setUserDetailsService(userDetailsService());
        authprovider.setPasswordEncoder(passwordEncoder());

        return authprovider;
    }

}
