package lk.saranga.services;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface CrudServices <T,ID> {
    public boolean save(T t) throws SQLException, ClassNotFoundException;
    public boolean upadte(T t ) throws SQLException, ClassNotFoundException;
    public boolean delete(ID id) throws SQLException, ClassNotFoundException;
    public Optional<T> search(ID id) throws SQLException, ClassNotFoundException;
    public List<T> getAll() throws SQLException, ClassNotFoundException;
}
