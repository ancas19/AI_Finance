package co.com.ai_finance.config;

import co.com.ai_finance.api.mapper.UserMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.FilterType;

@Configuration
@ComponentScan(basePackages = "co.com.ai_finance.usecase", includeFilters = {@ComponentScan.Filter(type = FilterType.REGEX, pattern = "^.+UseCase$")}, useDefaultFilters = false)
public class BeansConfig {

    @Bean
    public UserMapper userMapper() {
        return new UserMapper();
    }
}
