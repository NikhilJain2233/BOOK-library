package book.com.example.book.demo.repository;

import book.com.example.book.demo.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthRepository extends JpaRepository<User ,Long>{
    User findByEmail(String email);

}
