package lk.saranga.repo.custom.IMPL;

import lk.saranga.entity.custom.Cart;
import lk.saranga.entity.custom.LineChartDetail;
import lk.saranga.entity.custom.PieCartItem;
import lk.saranga.entity.custom.Product;
import lk.saranga.repo.CrudReposertory;
import lk.saranga.repo.custom.CartReposertory;
import lk.saranga.util.CrudUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CartReposertoryIMPL implements CartReposertory {

    @Override
    public boolean save(Cart cart) throws SQLException, ClassNotFoundException {
        String sql = "INSERT INTO cart (order_id, product_id, quantiy) VALUES (?,?,?);";
        return CrudUtil.execute(sql, cart.getOrderId(), cart.getProductId(), cart.getQuantity());
    }

    @Override
    public boolean update(Cart cart) throws SQLException, ClassNotFoundException {
        String sql = "UPDATE cart SET quantiy = ? WHERE id = ?;";
        return CrudUtil.execute(sql, cart.getQuantity(), cart.getId());
    }

    @Override
    public boolean delete(Integer integer) throws SQLException, ClassNotFoundException {
        String sql = "DELETE FROM cart WHERE product_id = ?;";
        return CrudUtil.execute(sql, integer);
    }

    @Override
    public Optional<Cart> search(Integer integer) throws SQLException, ClassNotFoundException {

        return Optional.empty();
    }

    @Override
    public List<Cart> getAll() throws SQLException, ClassNotFoundException {
        String sql = "SELECT full_name,gender,phone_no,email,address,imagePath FROM cart INNER JOIN customer ON customer.id = cart.customer_id INNER JOIN orders ON cart.order_id = orders.id WHERE order_id = 46791;";
        ResultSet resultSet = CrudUtil.execute(sql);
        return List.of();
    }

    @Override
    public Optional<Cart> serachByProductId(int productId,int orderId) throws SQLException, ClassNotFoundException {
        String sql = "SELECT id,order_id,product_id,quantiy FROM cart WHERE order_id = ? AND product_id = ?;";
        ResultSet resultSet = CrudUtil.execute(sql, orderId, productId);
        if (resultSet.next()) {
            Cart cart = new Cart();
            cart.setId(resultSet.getInt(1));
            cart.setOrderId(resultSet.getInt(2));
            cart.setCustomerId(0);
            cart.setProductId(resultSet.getInt(3));
            cart.setQuantity(resultSet.getInt(4));
            return Optional.of(cart);
        }
        return Optional.empty();
    }

    @Override
    public List<Product> getAllCart() throws SQLException, ClassNotFoundException {
        String sql = "SELECT p.id,p.name, p.price, c.quantiy, p.category, p.points, p.imagePath FROM cart AS c INNER JOIN product AS p ON c.product_id = p.id WHERE customer_id IS NULL;";
        ResultSet resultSet = CrudUtil.execute(sql);
        ArrayList<Product> carts = new ArrayList<>();
        while(resultSet.next()) {
            Product product = new Product();
            product.setId(resultSet.getInt(1));
            product.setName(resultSet.getString(2));
            product.setPrice(resultSet.getDouble(3));
            product.setQuantity(resultSet.getInt(4));
            product.setCategory(resultSet.getString(5));
            product.setPoints(resultSet.getDouble(6));
            product.setImagePath(resultSet.getString(7));
            carts.add(product);
        }
        return carts;
    }

    @Override
    public boolean deleteAll() throws SQLException, ClassNotFoundException {
        String sql = "DELETE FROM cart WHERE customer_id IS NULL";
        return CrudUtil.execute(sql);
    }

    @Override
    public boolean updateQuantity(int id, int quantity) throws SQLException, ClassNotFoundException {
        String sql = "UPDATE cart SET quantiy = ? WHERE product_id = ?";
        return CrudUtil.execute(sql,quantity,id);
    }

    @Override
    public Optional<Integer> getAllprice(int orderId) throws SQLException, ClassNotFoundException {
        String sql = "SELECT SUM(quantiy * price) FROM cart INNER JOIN product ON cart.product_id = product.id WHERE order_id = ?;";
        ResultSet resultSet = CrudUtil.execute(sql,orderId);
        if(resultSet.next()) {
            return Optional.of(resultSet.getInt(1));
        }
        return Optional.empty();
    }

    @Override
    public boolean updateCustomer(int orderId, int cusId) throws SQLException, ClassNotFoundException {
        String sql = "UPDATE cart SET customer_id = ? WHERE order_id = ?;";
        return CrudUtil.execute(sql, cusId, orderId);
    }

    @Override
    public  List<PieCartItem> getPieChartDetails(String date) throws SQLException, ClassNotFoundException {
        String sql = "";
        if(date.toLowerCase().startsWith("week"))
            sql = "SELECT SUM(quantiy),category FROM cart INNER JOIN product ON cart.product_id = product.id INNER JOIN orders ON cart.order_id = orders.id WHERE date BETWEEN CURRENT_DATE() - INTERVAL 6 DAY AND CURRENT_DATE() GROUP BY category;";
        else if (date.toLowerCase().startsWith("today"))
            sql = "SELECT SUM(quantiy),category FROM cart INNER JOIN product ON cart.product_id = product.id INNER JOIN orders ON cart.order_id = orders.id WHERE date = CURRENT_DATE() GROUP BY category;";
        else if (date.toLowerCase().startsWith("month"))
            sql = "SELECT SUM(quantiy),category FROM cart INNER JOIN product ON cart.product_id = product.id INNER JOIN orders ON cart.order_id = orders.id WHERE date BETWEEN CURRENT_DATE() - INTERVAL 1 MONTH AND CURRENT_DATE() GROUP BY category;";
        else if (date.toLowerCase().startsWith("year"))
            sql = "SELECT SUM(quantiy),category FROM cart INNER JOIN product ON cart.product_id = product.id INNER JOIN orders ON cart.order_id = orders.id WHERE date BETWEEN CURRENT_DATE() - INTERVAL 1 YEAR AND CURRENT_DATE() GROUP BY category;";

        ResultSet resultSet = CrudUtil.execute(sql);
        ArrayList<PieCartItem> list = new ArrayList<>();
        while (resultSet.next()) {
            int quantity = resultSet.getInt(1);
            String category = resultSet.getString(2);
            PieCartItem pieCartItem = new PieCartItem(category, quantity);
            list.add(pieCartItem);
        }
        return list;
    }

    @Override
    public List<LineChartDetail> getLineChartDetails() throws SQLException, ClassNotFoundException {
        String sql = "SELECT COUNT(order_id),SUM(total) FROM cart INNER JOIN orders ON cart.order_id = orders.id GROUP BY date;";
        ResultSet resultSet = CrudUtil.execute(sql);
        ArrayList<LineChartDetail> list = new ArrayList<>();
        while (resultSet.next()) {
            LineChartDetail lineChartDetail = new LineChartDetail(resultSet.getInt(1), resultSet.getDouble(2));
            list.add(lineChartDetail);
        }
        return list;
    }

    @Override
    public List<Product> getAllProducts(int orderId) throws SQLException, ClassNotFoundException {
        String sql ="SELECT  imagePath,name,quantiy,price FROM cart INNER JOIN product ON cart.product_id = product.id WHERE order_id = ?;";
        ResultSet resultSet = CrudUtil.execute(sql, orderId);
        ArrayList<Product> products = new ArrayList<>();
        while (resultSet.next()) {
            Product product = new Product();
            product.setImagePath(resultSet.getString(1));
            product.setName(resultSet.getString(2));
            product.setQuantity(resultSet.getInt(3));
            product.setPrice(resultSet.getDouble(4));

            products.add(product);
        }
        return products;
    }

}
