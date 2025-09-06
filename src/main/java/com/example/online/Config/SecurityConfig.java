import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.context.annotation.Bean;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/h2-console/**").permitAll() // اجازه دسترسی به H2 Console
                        .anyRequest().authenticated()
                )
                .csrf(csrf -> csrf.disable()) // برای H2 Console باید CSRF غیرفعال بشه
                .headers(headers -> headers.frameOptions(frame -> frame.disable())); // اجازه iframe برای H2

        return http.build();
    }
}
