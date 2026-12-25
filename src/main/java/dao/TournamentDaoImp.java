package dao;

import model.Tournament;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.List;
import java.util.Optional;

public class TournamentDaoImp implements TournamentDao {

    private final SessionFactory sessionFactory;

    public TournamentDaoImp(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Override
    public Tournament save(Tournament tournament) {

        if (tournament == null) {
            throw new IllegalArgumentException("tournament no puede ser null");
        }

        Transaction tx = null;

        try (Session session = sessionFactory.openSession()) {

            tx = session.beginTransaction();

            Tournament managed;

            if (tournament.getId() == null) {
                session.persist(tournament);
                managed = tournament;
            } else {
                managed = session.merge(tournament);
            }

            tx.commit();
            return managed;

        } catch (RuntimeException e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            throw e;
        }
    }

    @Override
    public Optional<Tournament> findById(Long id) {

        if (id == null) {
            throw new IllegalArgumentException("id no puede ser null");
        }

        try (Session session = sessionFactory.openSession()) {

            session.setDefaultReadOnly(true);

            return Optional.ofNullable(session.find(Tournament.class, id));
        }
    }

    @Override
    public List<Tournament> findAll() {

        try (Session session = sessionFactory.openSession()) {

            session.setDefaultReadOnly(true);

            return session.createSelectionQuery(
                    "from Tournament", Tournament.class
            ).getResultList();
        }
    }

    @Override
    public Optional<Tournament> findByName(String name) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name no puede ser null o vacío");
        }

        try (Session session = sessionFactory.openSession()) {

            session.setDefaultReadOnly(true);

            return session.createSelectionQuery(
                            "select t from Tournament t where t.name = :name",
                            Tournament.class
                    )
                    .setParameter("name", name)
                    .uniqueResultOptional();
        }
    }

    @Override
    public void delete(Long id) {

        if (id == null) {
            throw new IllegalArgumentException("id no puede ser null");
        }

        Transaction tx = null;

        try (Session session = sessionFactory.openSession()) {

            tx = session.beginTransaction();

            Tournament tournament = session.find(Tournament.class, id);

            if (tournament != null) {
                session.remove(tournament);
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