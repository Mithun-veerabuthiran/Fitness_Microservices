package com.fitness.activityservice.Service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientException;
import org.springframework.web.reactive.function.client.WebClientResponseException;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserValidationService {
private final WebClient userServiceWebClient;
public Boolean validateUser(String userId){
    log.info("Calling User Validateion API for UserId : {}", userId);

    try {
        return  userServiceWebClient.get()
                .uri("/api/users/{userId}/validate",userId)
                .retrieve() // to make the api call
                .bodyToMono(Boolean.class)
                .block() ;
    } catch (WebClientResponseException e) {
        if (e.getStatusCode() == HttpStatus.NOT_FOUND){
            throw  new RuntimeException("User Not Found:"+userId);
        }// for futher development i can have the check here
        else if (e.getStatusCode() == HttpStatus.BAD_REQUEST) {
            throw  new RuntimeException("Bad Request or Invalid User Id:"+userId);

        }
    }


    return false;
}
}
