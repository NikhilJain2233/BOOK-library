package book.com.example.book.demo.service;

import book.com.example.book.demo.model.Favorite;
import book.com.example.book.demo.repository.FavoriteRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FavoriteService {

    @Autowired
    private FavoriteRepository favoriteRepository;



    public Favorite saveFavorite(
            Favorite favorite
    ) {

        return favoriteRepository.save(
                favorite
        );

    }



    public List<Favorite> getUserFavorites(
            Long userId
    ) {

        return favoriteRepository.findByUserId(
                userId
        );

    }

}