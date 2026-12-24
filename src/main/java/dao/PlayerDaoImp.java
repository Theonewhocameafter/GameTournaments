package dao;

import model.Player;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.List;
import java.util.Optional;

public class PlayerDaoImp implements PlayerDao {

    private final SessionFactory sessionFactory;

    public PlayerDaoImp(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Override
    public Player save(Player player) {
        if (player == null) {
            throw new IllegalArgumentException("player no puede ser null");
        }

        Transaction tx = null;
        try(Session session = sessionFactory.openSession()) {

            tx = session.beginTransaction();

            Player managed;
            if(player.getId() == null) {
                session.persist(player);
                managed = player;
            } else{
                managed = session.merge(player);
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
    public Optional<Player> findById(Long id) {

        if(id == null) {
            throw new IllegalArgumentException("id no puede ser null");
        }

        try(Session session = sessionFactory.openSession()) {

            session.setDefaultReadOnly(true);
            return Optional.ofNullable(session.find(Player.class, id));

        }

    }

    @Override
    public List<Player> findAll() {

        try(Session session = sessionFactory.openSession()) {
            session.setDefaultReadOnly(true);
            return session.createSelectionQuery("from Player", Player.class).getResultList();
        }

    }

    @Override
    public Optional<Player> findByName(String name) {

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("name no puede ser null o vacío");
        }


        try(Session session = sessionFactory.openSession()) {
            session.setDefaultReadOnly(true);

            return session.createSelectionQuery("select p from Player p where p.name = :name", Player.class)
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
        try(Session session = sessionFactory.openSession()) {

            tx = session.beginTransaction();
            Player player = session.find(Player.class, id);

            if(player != null) {
                session.remove(player);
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
