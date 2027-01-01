package co.com.ai_finance.api.controllers.routes;

import co.com.ai_finance.api.controllers.handlers.UsersHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

@Configuration
public class UsersRouteRest {

    private final UsersHandler usersHandler;

    public UsersRouteRest(UsersHandler usersHandler) {
        this.usersHandler = usersHandler;
    }


    @Bean
    public RouterFunction<ServerResponse> usersRouter(){
        return RouterFunctions.route()
                .POST("/users", usersHandler::createUser)
                .build();
    }
}
