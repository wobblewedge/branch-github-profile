Steps to run:

- mvn clean install
- run Application.class

Server info: http://localhost:8080/octocat or http://localhost:8080/swagger-ui/index.html

Key Points:
1. There's a swagger contract in the resources folder.
2. I chose to use a fully supported github-api library rather than write a feignclient or a webclient implementation to interact with github. Docs here: https://hub4j.github.io/github-api/ 
3. Rather than write extensive mockito/mockmvc tests, I used my time to provide more functionality in the form of a ControllerAdvice implementation and a Swagger Contract. Please be assured that in a real-world setting, testing would be written for the service layer, the rest controller layer, and the ControllerExceptionHandler class.
4. Tools I used here-- lombok, swagger/openapi, spring boot caching. I really like to use the swagger document as a source for generating api models in the target folder. In my opinion it declutters the src folder and ties development to the contract declaratively.

Swagger Info:
Please navigate to [github-profile-service.yaml](src/main/resources/github-profile-service.yaml)
to view the swagger contract for interacting with this api. 
 http://localhost:8080/swagger-ui/index.html#/
The swagger ui is interactive.use this to submit api requests if preferred:
![](/Users/andrewbrown/Desktop/Screenshot 2026-03-06 at 1.07.48 PM.png)
