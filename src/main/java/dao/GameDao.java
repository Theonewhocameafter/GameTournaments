package dao;

import model.Game;

import java.util.List;
import java.util.Optional;

public interface GameDao {

    Game save(Game game);

    Optional<Game> findById(Long id);
    List<Game> findAll();

    Optional<Game> findByName(String nickname);

    void delete(Long id);
}
