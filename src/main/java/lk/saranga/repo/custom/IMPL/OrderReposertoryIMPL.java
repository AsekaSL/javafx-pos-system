package lk.saranga.repo.custom.IMPL;

import lk.saranga.entity.custom.Order;
import lk.saranga.entity.custom.Product;
import lk.saranga.repo.custom.OrderReposertory;
import lk.saranga.util.CrudUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class OrderReposertoryIMPL implements OrderReposertory {
    @Override
    public boolean save(Order order) throws SQLException, ClassNotFoundException {
        String sql = "INSERT INTO orders (id) VALUES (?);";
        return CrudUtil.execute(sql,order.getId());
    }

    @Override
    public boolean update(Order order) throws SQLException, ClassNotFoundException {
        String sql = "UPDATE orders SET total = ?, place_order=?, tax = ? , discount = ? ,date = CURRENT_DATE() WHERE id = ?;";
        return CrudUtil.execute(sql,order.getTotal(), order.isPlaceOrder(), order.getTax(),order.getDiscount(),order.getId());
    }

    @Override
    public boolean delete(Integer integer) throws SQLException, ClassNotFoundException {
        return false;
    }

    @Override
    public Optional<Order> search(Integer integer) throws SQLException, ClassNotFoundException {
        String sql = "SELECT * FROM orders WHERE id = ?;";
        ResultSet resultSet = CrudUtil.execute(sql, integer);
        if (resultSet.next()) {
            Order order = new Order(resultSet.getInt(1),resultSet.getDouble(2), resultSet.getBoolean(3), resultSet.getDouble(4), resultSet.getDouble(5));
            return Optional.of(order);
        }
        return Optional.empty();
    }

    @Override
    public List<Order> getAll() throws SQLException, ClassNotFoundException {
        String sql = "SELECT * FROM orders;";
        ResultSet resultSet = CrudUtil.execute(sql);
        ArrayList<Order> list = new ArrayList<>();
        while ( resultSet.next() ) {
            Order order = new Order(resultSet.getInt(1), resultSet.getDouble(2), resultSet.getBoolean(3), resultSet.getDouble(4), resultSet.getDouble(5));
            list.add(order);
        }
        return list;
    }

    @Override
    public int serachOrder() throws SQLException, ClassNotFoundException {
        String sql = "SELECT id FROM orders WHERE total IS NULL;";
        ResultSet resultSet = CrudUtil.execute(sql);
        if (resultSet.next()) {
            return resultSet.getInt(1);
        }else {
            return -1;
        }
    }

    @Override
    public boolean deleteAll() throws SQLException, ClassNotFoundException {
        String sql = "DELETE FROM orders WHERE total IS NULL;";
        return CrudUtil.execute(sql);
    }

    @Override
    public Optional<Integer> getLast() throws SQLException, ClassNotFoundException {
        String sql = "SELECT * FROM orders WHERE total IS NULL;";
        ResultSet resultSet = CrudUtil.execute(sql);
        if(resultSet.next()) {
            return Optional.of(resultSet.getInt(1));
        }
        return Optional.empty();
    }

    @Override
    public int searchLast() throws SQLException, ClassNotFoundException {
        String sql = "SELECT * FROM orders ORDER BY id DESC LIMIT 1;";
        ResultSet resultSet = CrudUtil.execute(sql);
        if(resultSet.next()) {
            return resultSet.getInt(1);
        }
        return -1;
    }

    @Override
    public boolean updateStatus(boolean status,int orderId) throws SQLException, ClassNotFoundException {
        String sql = "UPDATE orders SET place_order = ? WHERE id = ?;";
        return CrudUtil.execute(sql, status, orderId);
    }

    @Override
    public double searchPrice(String date) throws SQLException, ClassNotFoundException {
        String sql = "";
        if (date.toLowerCase().startsWith("today")) sql = "SELECT SUM(total) FROM orders WHERE date = CURRENT_DATE();";
        else if (date.toLowerCase().startsWith("all")) sql = "SELECT SUM(total) FROM orders;";
        else if (date.toLowerCase().startsWith("week")) sql = "SELECT SUM(total) FROM orders WHERE date BETWEEN CURRENT_DATE() - INTERVAL 6 DAY AND CURRENT_DATE();";
        else if (date.toLowerCase().startsWith("month")) sql = "SELECT SUM(total) FROM orders WHERE date BETWEEN CURRENT_DATE() - INTERVAL 1 MONTH AND CURRENT_DATE();";
        else if (date.toLowerCase().startsWith("year")) sql = "SELECT SUM(total) FROM orders WHERE date BETWEEN CURRENT_DATE() - INTERVAL 1 YEAR AND CURRENT_DATE();";


        ResultSet resultSet = CrudUtil.execute(sql);
        if (resultSet.next()) {
            return resultSet.getInt(1);
        }
        return -1;
    }

    @Override
    public List<Product> serchProduct(String date) throws SQLException, ClassNotFoundException {
        String sql = "";
        if(date.toLowerCase().startsWith("week"))
            sql = "SELECT product_id, name, price,SUM(quantiy) AS items,category,points,imagePath AS items FROM cart INNER JOIN product ON cart.product_id = product.id INNER JOIN orders ON cart.order_id = orders.id WHERE date BETWEEN CURRENT_DATE() - INTERVAL 6 DAY AND CURRENT_DATE() GROUP BY product_id ORDER BY items DESC;";
        else if (date.toLowerCase().startsWith("today"))
            sql = "SELECT product_id, name, price,SUM(quantiy) AS items,category,points,imagePath AS items FROM cart INNER JOIN product ON cart.product_id = product.id INNER JOIN orders ON cart.order_id = orders.id WHERE date = CURRENT_DATE() GROUP BY product_id ORDER BY items DESC;";
        else if (date.toLowerCase().startsWith("month"))
            sql = "SELECT product_id, name, price,SUM(quantiy) AS items,category,points,imagePath AS items FROM cart INNER JOIN product ON cart.product_id = product.id INNER JOIN orders ON cart.order_id = orders.id WHERE date BETWEEN CURRENT_DATE() - INTERVAL 1 MONTH AND CURRENT_DATE() GROUP BY product_id ORDER BY items DESC;";
        else if (date.toLowerCase().startsWith("year"))
            sql = "SELECT product_id, name, price,SUM(quantiy) AS items,category,points,imagePath AS items FROM cart INNER JOIN product ON cart.product_id = product.id INNER JOIN orders ON cart.order_id = orders.id WHERE date BETWEEN CURRENT_DATE() - INTERVAL 1 YEAR AND CURRENT_DATE() GROUP BY product_id ORDER BY items DESC;";

        ResultSet resultSet = CrudUtil.execute(sql);
        ArrayList<Product> list = new ArrayList<>();
        while(resultSet.next()) {
            Product product = new Product(resultSet.getInt(1), resultSet.getString(2), resultSet.getDouble(3), resultSet.getInt(4), resultSet.getString(5), resultSet.getDouble(6), resultSet.getString(7));
            list.add(product);
        }
        return list;
    }
}
