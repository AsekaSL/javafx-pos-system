package lk.saranga.repo;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface CrudReposertory<T,ID> {
    public boolean save(T t) throws SQLException, ClassNotFoundException;
    public boolean update(T t) throws SQLException, ClassNotFoundException;
    public boolean delete(ID id) throws SQLException, ClassNotFoundException;
    public Optional<T> search(ID id) throws SQLException, ClassNotFoundException;
    public List<T> getAll() throws SQLException, ClassNotFoundException;
}
