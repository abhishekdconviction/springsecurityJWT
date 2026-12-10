package SpringSecurityJWT.config;

import org.springframework.security.core.userdetails.User;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
public class SecurityConfig {

    @Bean
    public UserDetailsService userDetailsService(){
        UserDetails adminUser = User.withDefaultPasswordEncoder().username("admin")
                                    .password("abhishek@123")
                                    .roles("ADMIN")
                                    .build();

        UserDetails normalUser = User.withDefaultPasswordEncoder()
                                     .username("user")
                                     .password("user@456")
                                     .build();
        return new InMemoryUserDetailsManager(adminUser, normalUser);

    }


}
