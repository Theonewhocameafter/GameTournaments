package dao;

import model.Game;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.List;
import java.util.Optional;

public class GameDaoImp implements GameDao {

    private final SessionFactory sessionFactory;

    public GameDaoImp(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Override
    public Game save(Game game) {

        if(game == null){
            throw new IllegalArgumentException("game no puede ser null");
        }

        Transaction tx = null;

        try(Session session = sessionFactory.openSession()){

            tx = session.beginTransaction();

            Game managed;

            if(game.getId() == null){
                session.persist(game);
                managed = game;
            } else {
                managed = session.merge(game);
            }

            tx.commit();
            return managed;

        } catch (RuntimeException e){
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            throw e;
        }
    }

    @Override
    public Optional<Game> findById(Long id) {

        if(id == null){
            throw new IllegalArgumentException("id no puede ser null");
        }

        try(Session session = sessionFactory.openSession()){

            session.setDefaultReadOnly(true);

            return Optional.ofNullable(session.find(Game.class, id));
        }
    }

    @Override
    public List<Game> findAll() {

        try(Session session = sessionFactory.openSession()){
            session.setDefaultReadOnly(true);
            return session.createSelectionQuery("from Game",  Game.class).getResultList();
        }

    }

    @Override
    public Optional<Game> findByName(String name) {

        if(name == null || name.isBlank()){
            throw new IllegalArgumentException("nickname no puede ser null");
        }

        try(Session session = sessionFactory.openSession()){
            session.setDefaultReadOnly(true);

            return session.createSelectionQuery("select g from Game g where g.name = :name", Game.class)
                    .setParameter("name", name)
                    .uniqueResultOptional();

        }

    }

    @Override
    public void delete(Long id) {

        if(id == null){
            throw new IllegalArgumentException("id no puede ser null");
        }

        Transaction tx = null;
        try(Session session = sessionFactory.openSession()){

            tx = session.beginTransaction();

            Game managed = session.find(Game.class, id);

            if(managed != null){
                session.remove(managed);
            }

            tx.commit();

        } catch (RuntimeException e){
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            throw e;
        }

    }
}
