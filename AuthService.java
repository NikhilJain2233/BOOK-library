package book.com.example.book.demo.service;

import book.com.example.book.demo.model.User;
import book.com.example.book.demo.repository.AuthRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private AuthRepository authRepository;


    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public User signup(User user) {

        if (authRepository.findByEmail(user.getEmail()) != null) {
            throw new RuntimeException("Email already exists");
        }


        user.setPassword(passwordEncoder.encode(user.getPassword()));

        return authRepository.save(user);
    }

    public String login(User user) {

        User existingUser = authRepository.findByEmail(user.getEmail());


        if (existingUser == null) {
            throw new RuntimeException("User not found");
        }


        if (!passwordEncoder.matches(user.getPassword(), existingUser.getPassword())) {
            throw new RuntimeException("Incorrect password");
        }

        return "Login successful";
    }
}