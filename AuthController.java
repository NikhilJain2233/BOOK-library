package book.com.example.book.demo.controller;
import java.net.URLEncoder;
import book.com.example.book.demo.model.User;
import book.com.example.book.demo.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;
import org.springframework.beans.factory.annotation.Value;



@RestController
@RequestMapping("/auth")
@CrossOrigin("*")
public class AuthController {


    @Value("${google.books.api.key}")
    private String apiKey;

    @Autowired
    private AuthService authService;

    @PostMapping("/signup")
    public ResponseEntity<?> signup(@RequestBody User user) {
        try {
            User saved = authService.signup(user);
            saved.setPassword(null);
            return ResponseEntity.status(201).body(saved);
        } catch (RuntimeException e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user) {
        try {
            String result = authService.login(user);
            return ResponseEntity.ok(result);
        } catch (RuntimeException e) {
            return ResponseEntity.status(401).body(e.getMessage());
        }
    }

    @GetMapping("/books/search")
    public ResponseEntity<?> searchBooks(@RequestParam String q) {

        try {
            RestTemplate restTemplate =
                    new RestTemplate();

            String url = "https://www.googleapis.com/books/v1/volumes?q="+ q  + "&maxResults=12";

            String response =
                    restTemplate.getForObject(
                            url,
                            String.class
                    );

            return ResponseEntity.ok(response);

        }

        catch (Exception e) {

            e.printStackTrace();

            return ResponseEntity
                    .status(500)
                    .body(
                            "Search failed: "
                                    + e.getMessage()
                    );
        }
    }
    }


