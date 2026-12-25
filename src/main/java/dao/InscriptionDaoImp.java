
package dao;

import model.Inscription;
import model.Player;
import model.Tournament;

import jakarta.persistence.LockModeType;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

public class InscriptionDaoImp implements InscriptionDao {

    private final SessionFactory sessionFactory;

    public InscriptionDaoImp(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Override
    public void inscription(Long playerId, List<Long> tournamentsId, boolean paid) {

        if (playerId == null) {
            throw new IllegalArgumentException("playerId no puede ser null");
        }

        if (tournamentsId == null || tournamentsId.isEmpty()) {
            throw new IllegalArgumentException("tournamentsId no puede ser null o vacío");
        }

        Set<Long> orderedIds = new TreeSet<>();

        for (Long id : tournamentsId) {
            if (id == null) {
                throw new IllegalArgumentException("Un tournamentId no puede ser null");
            }

            if (!orderedIds.add(id)) {
                throw new IllegalArgumentException("Hay torneos duplicados en la lista");
            }
        }

        Transaction tx = null;

        try (Session session = sessionFactory.openSession()) {

            tx = session.beginTransaction();

            Player player = session.find(Player.class, playerId);

            if (player == null) {
                throw new IllegalArgumentException("El jugador no existe");
            }

            LocalDate inscriptionDate = LocalDate.now();

            for (Long id : orderedIds) {

                Tournament tournament = session.find(
                        Tournament.class,
                        id,
                        LockModeType.PESSIMISTIC_WRITE
                );

                if (tournament == null) {
                    throw new IllegalArgumentException(
                            "El torneo " + id + " no existe"
                    );
                }

                Long existing = session.createSelectionQuery(
                                "SELECT COUNT(i) FROM Inscription i " +
                                        "WHERE i.player.id = :playerId " +
                                        "AND i.tournament.id = :tournamentId",
                                Long.class
                        )
                        .setParameter("playerId", playerId)
                        .setParameter("tournamentId", id)
                        .getSingleResult();

                if (existing > 0) {
                    throw new IllegalStateException(
                            "El jugador ya está inscrito en el torneo " + id
                    );
                }

                tournament.reserveSpot();

                Inscription inscription = new Inscription(
                        player,
                        tournament,
                        inscriptionDate,
                        paid
                );

                session.persist(inscription);
            }

            tx.commit();

        } catch (RuntimeException e) {

            if (tx != null && tx.isActive()) {
                tx.rollback();
            }

            throw e;
        }
    }
}
