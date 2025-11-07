package example.repo;

public interface Repository<T> {

    void create(T model);

    void update(T model);
}
