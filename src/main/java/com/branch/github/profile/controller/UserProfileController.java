package com.branch.github.profile.controller;


import com.branch.github.profile.client.GithubClient;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.kohsuke.github.GHUser;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.ErrorResponseException;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequiredArgsConstructor
@ControllerAdvice
@Slf4j
public class UserProfileController {

    private final GithubClient githubClient;

    @GetMapping(value = "/{username}")
    public ResponseEntity<?> getGithubProfileByUsername(@NotBlank @Validated @PathVariable(value="username") String username) throws IOException {
        GHUser ghUser = githubClient.getGitHubUser(username);
        log.info("Github user found for username: {}", username);
        return new ResponseEntity<>(githubClient.constructGithubUserResponse(ghUser), HttpStatus.OK);
    }

    @RequestMapping("/error")
    public String errorPage(HttpServletRequest request, Model model) {
        throw new ErrorResponseException(HttpStatus.NOT_FOUND);
    }
}
