package com.branch.github.profile.client;

import lombok.extern.slf4j.Slf4j;
import org.kohsuke.github.GHFileNotFoundException;
import org.kohsuke.github.GHUser;
import org.kohsuke.github.GitHub;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import target.com.branch.github.profile.models.GithubProfileResponse;
import target.com.branch.github.profile.models.Repo;

import java.io.IOException;
import java.util.List;

@Slf4j
@Service
public class GithubClient {

    @Cacheable("users")
    public GHUser getGitHubUser(String username) throws IOException {
        var gitHub = GitHub.connectAnonymously();
        log.info("Connected to github api anonymously.");
        gitHub.checkApiUrlValidity();
        try{
           return gitHub.getUser(username);
        } catch (GHFileNotFoundException e){
            log.error(e.getLocalizedMessage());
            throw new IOException("User Not Found.");
        }
    }

    public GithubProfileResponse constructGithubUserResponse(GHUser user) throws IOException {
        var githubProfileResponse = new GithubProfileResponse();
        githubProfileResponse = mapGHUserToResponse(user);
        log.info(githubProfileResponse.getUserName());
        return githubProfileResponse;
    }

        public GithubProfileResponse mapGHUserToResponse(GHUser ghUser) throws IOException {
            var gitHubUserDTO = new GithubProfileResponse();
            gitHubUserDTO.setUserName(ghUser.getLogin());
            gitHubUserDTO.setDisplayName(ghUser.getName());
            gitHubUserDTO.setAvatar(ghUser.getAvatarUrl());
            gitHubUserDTO.setEmail(ghUser.getEmail());
            gitHubUserDTO.setGeoLocation(ghUser.getLocation());
            gitHubUserDTO.setUrl(ghUser.getUrl().toString());
            //Needs to be formatted
            gitHubUserDTO.setCreatedAt(ghUser.getCreatedAt().toString());

            //listRepositories is a pagedIterable, so it needs to be turned into a list in order to access the entirety of a users repositories with flipping pages.
            List<Repo> repos = ghUser.listRepositories().toList().stream().map(r-> {
                Repo repo = new Repo();
                repo.setName(r.getName());
                repo.setUrl(r.getUrl().toString());
                return repo;
            }).toList();
            gitHubUserDTO.setRepos(repos);

            return gitHubUserDTO;
        }
}
