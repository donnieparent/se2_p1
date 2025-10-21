package p466.student_scheduler.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {
   @Bean
   SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
      http
         .csrf(csrf -> csrf.disable())
         .authorizeHttpRequests(auth -> auth
            .requestMatchers("/", "/semesters", "/catalog", "/css/**", "/js/**", "/images/**", "/webjars/**").permitAll()
            .anyRequest().authenticated()
         )
         .formLogin(form -> form
            .defaultSuccessUrl("/semesters", true)
         )
         .logout(l -> l.logoutSuccessUrl("/").permitAll());
      return http.build();
   }
}
