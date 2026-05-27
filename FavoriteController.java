package book.com.example.book.demo.controller;

import book.com.example.book.demo.model.Favorite;
import book.com.example.book.demo.service.FavoriteService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/favorites")
@CrossOrigin("*")
public class FavoriteController {

    @Autowired
    private FavoriteService favoriteService;



    @PostMapping("/add")
    public ResponseEntity<?> addFavorite(
            @RequestBody Favorite favorite
    ) {

        Favorite savedFavorite =
                favoriteService.saveFavorite(
                        favorite
                );

        return ResponseEntity.ok(
                savedFavorite
        );

    }



    @GetMapping("/{userId}")
    public ResponseEntity<?> getFavorites(
            @PathVariable Long userId
    ) {

        List<Favorite> favorites =
                favoriteService.getUserFavorites(
                        userId
                );

        return ResponseEntity.ok(
                favorites
        );

    }

}