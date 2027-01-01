package co.com.ai_finance.r2dbc.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.domain.ReactiveAuditorAware;
import org.springframework.data.r2dbc.config.EnableR2dbcAuditing;
import org.springframework.data.annotation.Id;
import org.springframework.data.r2dbc.mapping.event.BeforeConvertCallback;
import org.springframework.util.ClassUtils;
import org.springframework.util.ReflectionUtils;
import reactor.core.publisher.Mono;

import java.util.UUID;


@Configuration
@EnableR2dbcAuditing(auditorAwareRef = "auditorAware")
public class R2dbcAuditConfig {
    @Bean
    public ReactiveAuditorAware<String> auditorAware() {
        return ()-> Mono.just("SYSTEM");
    }

    @Bean
    public BeforeConvertCallback<Object> uuidBeforeConvertCallback() {
        return (entity, table) -> {
            Class<?> entityType = ClassUtils.getUserClass(entity);

            ReflectionUtils.doWithFields(entityType, field -> {
                boolean isUuidId = field.isAnnotationPresent(Id.class) && UUID.class.equals(field.getType());
                if (isUuidId) {
                    ReflectionUtils.makeAccessible(field);

                    if (ReflectionUtils.getField(field, entity) == null) {
                        ReflectionUtils.setField(
                                field,
                                entity,
                                UUID.randomUUID()
                        );
                    }
                }
            });

            return Mono.just(entity);
        };
    }
}
