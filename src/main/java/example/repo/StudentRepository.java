package example.repo;

import example.model.Student;
import org.hibernate.Session;
import org.hibernate.query.Query;

import java.util.List;
import java.util.Optional;

public class StudentRepository extends RepositoryImpl<Student>{

    public List<Student> getAll(){
        try(Session session = sessionFactory.openSession()) {
            return session.createQuery("from Student s left join fetch s.schedules", Student.class).getResultList();
        }
    }

    public Optional<Student> getById(int id){
        try(Session session = sessionFactory.openSession()) {
            Query<Student> query = session.createQuery("from Student s left join fetch s.schedules where s.id = :id", Student.class);
            query.setParameter("id", id);

            return Optional.ofNullable(query.getSingleResultOrNull());
        }
    }
}
