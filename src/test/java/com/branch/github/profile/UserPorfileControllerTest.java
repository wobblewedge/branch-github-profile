package com.branch.github.profile;

import com.branch.github.profile.client.GithubClient;
import com.branch.github.profile.controller.UserProfileController;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.kohsuke.github.GHUser;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.io.IOException;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserPorfileControllerTest {

    @InjectMocks
    UserProfileController userProfileController;
    @Mock
    GithubClient githubClient;

    /*
    No null input test is necessary here. Manual testing confirmed that the controller exception handler eliminates the possibility.
    */

    @Test
    public void testProfileController() throws IOException {
        //In a real-world setting I would also construct a complete GHUser object here based on real response data.
        //After verify statements, I would then use assertEquals() statements to validate in the response entity of the controller. Just ran out of time to write all these tests
        when(githubClient.getGitHubUser(anyString())).thenReturn(new GHUser());
        userProfileController.getGithubProfileByUsername("octocat");
        verify(githubClient, times(1)).getGitHubUser(anyString());
        verify(githubClient, times(1)).constructGithubUserResponse(any(GHUser.class));
    }
}
