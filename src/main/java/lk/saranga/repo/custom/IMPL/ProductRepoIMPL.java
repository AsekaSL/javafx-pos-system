package lk.saranga.repo.custom.IMPL;

import lk.saranga.entity.custom.Product;
import lk.saranga.repo.custom.ProdctReposertory;
import lk.saranga.util.CrudUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProductRepoIMPL implements ProdctReposertory {
    @Override
    public boolean save(Product product) throws SQLException, ClassNotFoundException {
        String sql = "INSERT INTO product VALUES(?,?,?,?,?,?,?);";
        return CrudUtil.execute(sql, product.getId(), product.getName(),product.getPrice(), product.getQuantity(), product.getCategory(),product.getPoints(), product.getImagePath());
    }

    @Override
    public boolean update(Product product) throws SQLException, ClassNotFoundException {
        String sql = "UPDATE product SET name=?, price=?,quantity=?,category=?,imagePath=? WHERE id = ?;";
        return CrudUtil.execute(sql, product.getName(),product.getPrice(),product.getQuantity(), product.getCategory(),product.getImagePath(), product.getId());
    }

    @Override
    public boolean delete(Integer integer) throws SQLException, ClassNotFoundException {
        String sql = "DELETE FROM product WHERE id = ?;";
        return CrudUtil.execute(sql, integer);
    }

    @Override
    public Optional<Product> search(Integer integer) throws SQLException, ClassNotFoundException {
        String sql = "SELECT * FROM product WHERE id = ?;";
        ResultSet resultSet = CrudUtil.execute(sql, integer);
        Product product = new Product();
        if(resultSet.next()) {
            product.setId(resultSet.getInt(1));
            product.setName(resultSet.getString(2));
            product.setPrice(resultSet.getDouble(3));
            product.setQuantity(resultSet.getInt(4));
            product.setCategory(resultSet.getString(5));
            product.setPoints(resultSet.getDouble(6));
            product.setImagePath(resultSet.getString(7));
            return Optional.of(product);
        }
        return Optional.empty();
    }

    @Override
    public List<Product> getAll() throws SQLException, ClassNotFoundException {
        String sql = "SELECT * FROM product";
        ResultSet resultSet = CrudUtil.execute(sql);
        ArrayList<Product> list = new ArrayList<>();
        while (resultSet.next()) {
            Product product = new Product();
            product.setId(resultSet.getInt(1));
            product.setName(resultSet.getString(2));
            product.setPrice(resultSet.getDouble(3));
            product.setQuantity(resultSet.getInt(4));
            product.setCategory(resultSet.getString(5));
            product.setPoints(resultSet.getDouble(6));
            product.setImagePath(resultSet.getString(7));
            list.add(product);
        }
        return list;
    }

    @Override
    public int getLastItem() throws SQLException, ClassNotFoundException {
        String sql = "SELECT id FROM product ORDER BY id DESC LIMIT 1";
        ResultSet resultSet = CrudUtil.execute(sql);
        if (resultSet.next()) {
         return resultSet.getInt(1);
        }
        return 0;
    }

    @Override
    public List<Product> getWildCard(String name) throws SQLException, ClassNotFoundException {
        String sql = "SELECT * FROM product WHERE name LIKE ?;";
        ResultSet resultSet = CrudUtil.execute(sql, name);
        ArrayList<Product> list = new ArrayList<>();
        while(resultSet.next()) {
            System.out.println();
            Product product = new Product(resultSet.getInt(1), resultSet.getString(2), resultSet.getDouble(3), resultSet.getInt(4), resultSet.getString(5), resultSet.getDouble(6), resultSet.getString(7));
            list.add(product);
        }
        return list;
    }

    @Override
    public boolean updateQuantity(List<Product> list) throws SQLException, ClassNotFoundException {
        String sql = "UPDATE product SET quantity = ? WHERE id = ?;";
        boolean b = false;
        for (Product product : list) {
            b = CrudUtil.execute(sql,product.getQuantity(), product.getId());
        }
        return b;
    }
}
