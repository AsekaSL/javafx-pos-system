package lk.saranga.repo.custom;

import lk.saranga.entity.custom.Order;
import lk.saranga.entity.custom.Product;
import lk.saranga.repo.CrudReposertory;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface OrderReposertory extends CrudReposertory<Order,Integer> {
    public int serachOrder() throws SQLException, ClassNotFoundException;
    public boolean deleteAll() throws SQLException, ClassNotFoundException;
    public Optional<Integer> getLast() throws SQLException, ClassNotFoundException;
    public int searchLast() throws SQLException,ClassNotFoundException;
    public boolean updateStatus(boolean status,int orderId) throws  SQLException, ClassNotFoundException;
    public double searchPrice(String date) throws SQLException, ClassNotFoundException;
    public List<Product> serchProduct(String date) throws SQLException, ClassNotFoundException;
}
