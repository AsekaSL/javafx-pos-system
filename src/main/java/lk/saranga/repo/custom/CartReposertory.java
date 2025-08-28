package lk.saranga.repo.custom;

import lk.saranga.dto.custom.ProductDto;
import lk.saranga.entity.custom.Cart;
import lk.saranga.entity.custom.LineChartDetail;
import lk.saranga.entity.custom.PieCartItem;
import lk.saranga.entity.custom.Product;
import lk.saranga.repo.CrudReposertory;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface CartReposertory extends CrudReposertory<Cart, Integer> {
    public Optional<Cart> serachByProductId(int productId, int orderId) throws SQLException, ClassNotFoundException;
    public List<Product> getAllCart() throws SQLException, ClassNotFoundException;
    public boolean deleteAll() throws SQLException, ClassNotFoundException;
    public boolean updateQuantity(int id, int quantity) throws SQLException, ClassNotFoundException;
    public Optional<Integer> getAllprice(int orderId) throws SQLException, ClassNotFoundException;
    public boolean updateCustomer(int orderId, int cusId) throws SQLException, ClassNotFoundException;
    public List<PieCartItem> getPieChartDetails(String date) throws SQLException, ClassNotFoundException;
    public List<LineChartDetail> getLineChartDetails() throws SQLException,ClassNotFoundException;
    public List<Product> getAllProducts(int orderId) throws SQLException, ClassNotFoundException;
}
