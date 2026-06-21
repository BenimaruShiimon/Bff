package com.example.bffservice.client;

import com.example.bffservice.model.UserDto;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

@Component
public class UserServiceClient {
    private final RestClient restClient;
    private final String userServiceEndpoint;

    public UserServiceClient(@Value("${user-service.url}") String userServiceEndpoint) {
        this.userServiceEndpoint = userServiceEndpoint;
        this.restClient = RestClient.create();
    }

    public UserDto getUser(Long userId) {
        try {
            return restClient.get()
                    .uri(userServiceEndpoint + "/api/users/{userId}", userId)
                    .retrieve()
                    .body(UserDto.class);
        } catch (HttpClientErrorException.NotFound e) {
            return null;
        }
    }
}
