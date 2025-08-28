package lk.saranga.repo.custom;

import lk.saranga.entity.custom.Product;
import lk.saranga.repo.CrudReposertory;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface ProdctReposertory extends CrudReposertory<Product, Integer> {
    public int getLastItem() throws SQLException, ClassNotFoundException;
    public List<Product> getWildCard(String name) throws SQLException, ClassNotFoundException;
    public boolean updateQuantity(List<Product> list) throws SQLException, ClassNotFoundException;
}
