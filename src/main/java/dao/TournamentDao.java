package dao;

import model.Tournament;

import java.util.List;
import java.util.Optional;

public interface TournamentDao {

    Tournament save(Tournament tournament);

    Optional<Tournament> findById(Long id);

    List<Tournament> findAll();

    Optional<Tournament> findByName(String name);

    void delete(Long id);
}