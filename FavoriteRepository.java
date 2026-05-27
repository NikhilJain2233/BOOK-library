package book.com.example.book.demo.repository;

import book.com.example.book.demo.model.Favorite;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface FavoriteRepository extends JpaRepository<Favorite, Long> {

    List<Favorite.Favoritemodel> findByUserId(
            Long userId
    );

}