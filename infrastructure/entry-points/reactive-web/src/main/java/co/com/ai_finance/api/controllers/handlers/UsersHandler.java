package co.com.ai_finance.api.controllers.handlers;

import co.com.ai_finance.api.mapper.UserMapper;
import co.com.ai_finance.api.request.UserRequest;
import co.com.ai_finance.api.service.UsersAppService;
import co.com.ai_finance.api.utils.CustomValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class UsersHandler {

    private final CustomValidator validator;
    private final UsersAppService usersAppService;
    private final UserMapper userMapper;

    public Mono<ServerResponse> createUser(ServerRequest request){
        return request.bodyToMono(UserRequest.class)
                .flatMap(this.validator::validate)
                .map(this.userMapper::toUserModel)
                .flatMap(this.usersAppService::createUsers)
                .flatMap(userCreated->ServerResponse
                        .status(HttpStatus.CREATED)
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(userCreated)
                )
                .switchIfEmpty(ServerResponse.status(HttpStatus.NO_CONTENT).build());
    }
}
