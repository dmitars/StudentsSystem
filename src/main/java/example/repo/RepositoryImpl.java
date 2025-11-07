package example.repo;

import example.config.HibernateUtils;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import java.util.function.BiConsumer;

public abstract class RepositoryImpl<T> implements Repository<T> {
    protected SessionFactory sessionFactory;

    public RepositoryImpl() {
        sessionFactory = HibernateUtils.getSessionFactory();
    }

    @Override
    public void update(T model) {
        makeInTransaction(model, Session::merge);
    }

    public void delete(T model) {
        makeInTransaction(model, Session::remove);
    }

    public void create(T model) {
        makeInTransaction(model, Session::persist);
    }


    protected void makeInTransaction(T model, BiConsumer<Session, T> action) {
        Transaction transaction = null;
        try(Session session = sessionFactory.openSession()) {
            transaction = session.beginTransaction();
            action.accept(session, model);
            transaction.commit();
        } catch (Exception e) {
            if(transaction != null)
                transaction.rollback();
            throw e;
        }
    }
}
