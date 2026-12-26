package com.example.demo.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController // Combines @Controller and @ResponseBody (returns JSON/XML directly)
@RequestMapping("/api/v1/users") // Base URL path for all endpoints in this controller
@CrossOrigin(origins = "http://localhost:3000") // Enables CORS for a specific frontend domain
@Validated // Enables validation on method parameters (like @PathVariable and @RequestParam)
public class UserController {

    // 1. GET with Path Variable & Custom Response Status
    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK) // Explicitly sets the HTTP status code
    public UserDTO getUserById(
            @PathVariable("id") @Min(1) Long userId) { // Binds URL template variable
        return new UserDTO(userId, "Jane Doe", "jane@example.com");
    }

    // 2. GET with Query Parameters, Headers, and Cookies
    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<UserDTO>> searchUsers(
            @RequestParam(name = "role", defaultValue = "USER") String role, // ?role=ADMIN
            @RequestParam(required = false) Integer limit, // Optional query param
            @RequestHeader(value = "User-Agent", defaultValue = "Unknown") String userAgent, // Reads HTTP header
            @CookieValue(name = "session_id", required = false) String sessionId) { // Reads cookie

        List<UserDTO> users = List.of(new UserDTO(1L, "Jane Doe", "jane@example.com"));
        return ResponseEntity.ok()
                .header("X-Custom-Header", "Processed")
                .body(users);
    }

    // 3. POST with Request Body and Validation
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<UserDTO> createUser(
            @Valid @RequestBody UserDTO newUser) { // Deserializes JSON body & triggers validation
        newUser.setId(100L);
        return new ResponseEntity<>(newUser, HttpStatus.CREATED); // Returns 201 Created
    }

    // 4. PUT for Full Resource Update
    @PutMapping("/{id}")
    public ResponseEntity<UserDTO> updateUser(
            @PathVariable Long id,
            @Valid @RequestBody UserDTO updatedUser) {
        updatedUser.setId(id);
        return ResponseEntity.ok(updatedUser);
    }

    // 5. PATCH for Partial Resource Update
    @PatchMapping("/{id}")
    public ResponseEntity<UserDTO> patchUser(
            @PathVariable Long id,
            @RequestBody Map<String, Object> updates) {
        // Apply partial updates logic here
        return ResponseEntity.ok(new UserDTO(id, (String) updates.get("name"), "updated@example.com"));
    }

    // 6. DELETE Resource
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT) // Returns 204 No Content with empty body
    public void deleteUser(@PathVariable Long id) {
        // Delete logic here
    }

    // 7. Controller-Specific Exception Handling
    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> handleIllegalArgument(IllegalArgumentException ex) {
        return Map.of("error", ex.getMessage());
    }
}


public List<UserDto> getAllUsers(String token) {
    String url = "https://example.com";

    HttpHeaders headers = new HttpHeaders();
    headers.setBearerAuth(token);
    HttpEntity<Void> entity = new HttpEntity<>(headers);

    ResponseEntity<List<UserDto>> response = restTemplate.exchange(
        url,
        HttpMethod.GET,
        entity,
        new ParameterizedTypeReference<List<UserDto>>() {}
    );

    return response.getBody();
}


For cleaner microservice-to-microservice communication, you can wrap RestClient inside a declarative HTTP interface 
(similar to OpenFeign) without writing boilerplate implementation code:

@HttpExchange("/api/users")
public interface UserClient {

    @GetExchange
    List<User> getAllUsers();

    @GetExchange("/{id}")
    User getUserById(@PathVariable("id") Long id);

    @PostExchange
    User createUser(@RequestBody User user);
}


@Configuration
public class ClientConfig {

    @Bean
    public UserClient userClient(RestClient.Builder builder) {
        RestClient restClient = builder.baseUrl("https://example.com").build();
        RestClientAdapter adapter = RestClientAdapter.create(restClient);
        HttpServiceProxyFactory factory = HttpServiceProxyFactory.builderFor(adapter).build();

        return factory.createClient(UserClient.class);
    }
}