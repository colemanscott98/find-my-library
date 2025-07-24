package learn.library.security;

import org.springframework.context.annotation.Bean;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.List;

@EnableWebSecurity
public class SecurityConfig extends WebSecurityConfigurerAdapter {

    private final JwtConverter converter;

    public SecurityConfig(JwtConverter converter) {
        this.converter = converter;
    }

    @Override
    protected void configure(HttpSecurity http) throws Exception {
        // TODO add antMatchers here to configure access to specific API endpoints
        http.csrf().disable()
                .cors()
                .and()
                .authorizeRequests()
                .antMatchers("/api/user/authenticate").permitAll()
                .antMatchers("/api/user/register").permitAll()
                .antMatchers("/api/user/**").hasRole("USER")
                // LibraryController: GET for USER, others for ADMIN
                .antMatchers(HttpMethod.GET, "/api/library/**").hasRole("USER")
                .antMatchers(HttpMethod.POST, "/api/library").hasRole("ADMIN")
                .antMatchers(HttpMethod.PUT, "/api/library/**").hasRole("ADMIN")
                .antMatchers(HttpMethod.DELETE, "/api/library/**").hasRole("ADMIN")
                // BookController: GET for USER, others for ADMIN
                .antMatchers(HttpMethod.GET, "/api/book/**").hasRole("USER")
                .antMatchers(HttpMethod.POST, "/api/book").hasRole("USER")
                .antMatchers(HttpMethod.PUT, "/api/book/**").hasRole("ADMIN")
                .antMatchers(HttpMethod.DELETE, "/api/book/**").hasRole("ADMIN")
                // LibraryBookController: GET for USER, others for ADMIN
                .antMatchers(HttpMethod.GET, "/api/library-book/**").hasRole("USER")
                .antMatchers(HttpMethod.POST, "/api/library-book").hasRole("ADMIN")
                .antMatchers(HttpMethod.PUT, "/api/library-book/**").hasRole("ADMIN")
                .antMatchers(HttpMethod.DELETE, "/api/library-book/**").hasRole("ADMIN")
                // CheckoutController: GET for USER, others for ADMIN
                .antMatchers(HttpMethod.GET, "/api/checkout/**").hasRole("USER")
                .antMatchers(HttpMethod.POST, "/api/checkout").hasRole("ADMIN")
                .antMatchers(HttpMethod.PUT, "/api/checkout/**").hasRole("ADMIN")
                .antMatchers(HttpMethod.DELETE, "/api/checkout/**").hasRole("ADMIN")
                // DonationController: GET for USER, others for ADMIN
                .antMatchers(HttpMethod.GET, "/api/donation/**").hasRole("USER")
                .antMatchers(HttpMethod.POST, "/api/donation").hasRole("USER")
                .antMatchers(HttpMethod.PUT, "/api/donation/**").hasRole("ADMIN")
                .antMatchers(HttpMethod.DELETE, "/api/donation/**").hasRole("ADMIN")
                .anyRequest().authenticated()
                .and()
                .addFilter(new JwtRequestFilter(authenticationManager(), converter))
                .sessionManagement()
                .sessionCreationPolicy(SessionCreationPolicy.STATELESS);
    }

    @Override
    @Bean
    protected AuthenticationManager authenticationManager() throws Exception {
        return super.authenticationManager();
    }

    @Bean
    public CorsConfigurationSource corsConfigurationSource() {
        CorsConfiguration config = new CorsConfiguration();
        config.setAllowedOrigins(List.of("http://localhost:3000")); // Adjust as needed
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        config.setAllowedHeaders(List.of("*"));
        config.setAllowCredentials(true); // If using cookies or Authorization headers

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);
        return source;
    }

    @Bean
    public PasswordEncoder getEncoder() {
        return new BCryptPasswordEncoder();
    }

}
