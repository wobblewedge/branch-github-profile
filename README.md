Steps to run:

1. mvn clean install or mvn clean compile
2. run Application.class from the ide of your choice

Server info: http://localhost:8080/octocat or http://localhost:8080/swagger-ui/index.html

Key Points:
1. There's a swagger contract ([github-profile-service.yaml](src/main/resources/github-profile-service.yaml)) in the resources folder.
2. I chose to use a fully supported github-api library rather than write a feignclient or a webclient implementation to interact with github. Docs here: https://hub4j.github.io/github-api/ 
3. Rather than write extensive mockito/mockmvc tests, I used my time to provide more functionality in the form of a ControllerAdvice implementation and a Swagger Contract. Please be assured that in a real-world setting, testing would be written for the service layer, the rest controller layer, and the ControllerExceptionHandler class.
4. Tools I used here: lombok, openapi maven generator, spring boot caching/validation/web. 
5. I like to use the swagger document as a source for generating api models in the target folder. In my opinion it declutters the src folder and ties development to the contract declaratively.

**Need to have maven+java installed to run the application.
