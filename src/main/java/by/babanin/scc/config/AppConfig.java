package by.babanin.scc.config;

import by.babanin.scc.controller.converter.FormEntityConverter;
import by.babanin.scc.controller.converter.UserConverter;
import by.babanin.scc.controller.form.UserForm;
import by.babanin.scc.domain.User;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Configuration
public class AppConfig {

    @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public FormEntityConverter<UserForm, User> userConverter() {
        return new UserConverter();
    }
}
