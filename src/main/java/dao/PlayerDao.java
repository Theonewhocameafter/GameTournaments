package dao;

import model.Player;

import java.util.List;
import java.util.Optional;

public interface PlayerDao {

    Player save(Player player);

    Optional<Player> findById(Long id);
    List<Player> findAll();

    Optional<Player> findByName(String nickname);

    void delete(Long id);
}
