package lk.saranga.repo.custom.IMPL;

import lk.saranga.entity.custom.Customer;
import lk.saranga.entity.custom.CustomerDetails;
import lk.saranga.repo.custom.CustomerReposertory;
import lk.saranga.util.CrudUtil;

import java.sql.Array;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CustomerReposertoryIMPL implements CustomerReposertory {
    @Override
    public boolean save(Customer customer) throws SQLException, ClassNotFoundException {
        String sql = "INSERT INTO customer VALUES (?,?,?,?,?,?,?);";
        return CrudUtil.execute(sql, customer.getId(),customer.getName(),customer.getGender(), customer.getPhoneNumber(), customer.getEmail(), customer.getAddress(), customer.getImagePath());
    }

    @Override
    public boolean update(Customer customer) throws SQLException, ClassNotFoundException {
        String sql = "UPDATE customer SET full_name=?,gender=?,phone_no=?,email = ?, address = ?, imagePath= ? WHERE id = ?;";
        return CrudUtil.execute(sql,customer.getName(), customer.getGender(), customer.getPhoneNumber(), customer.getEmail(), customer.getAddress(), customer.getImagePath() , customer.getId());
    }

    @Override
    public boolean delete(Integer integer) throws SQLException, ClassNotFoundException {
        String sql = "DELETE FROM customer WHERE id = ?;";
        return CrudUtil.execute(sql, integer);
    }

    @Override
    public Optional<Customer> search(Integer integer) throws SQLException, ClassNotFoundException {
        String sql = "SELECT * FROM customer WHERE id = ?;";
        ResultSet resultSet = CrudUtil.execute(sql, integer);
        if ( resultSet.next()) {
            Customer customer = new Customer();
            customer.setId(resultSet.getInt(1));
            customer.setName(resultSet.getString(2));
            customer.setGender(resultSet.getString(3));
            customer.setPhoneNumber(resultSet.getString(4));
            customer.setEmail(resultSet.getString(5));
            customer.setAddress(resultSet.getString(6));
            customer.setImagePath(resultSet.getString(7));

            return Optional.of(customer);
        }
        return Optional.empty();
    }

    @Override
    public Optional<Customer> getLastCustomer() throws SQLException, ClassNotFoundException {
        String sql = "SELECT * FROM customer ORDER BY id DESC LIMIT 1;";
        ResultSet resultSet = CrudUtil.execute(sql);
        if ( resultSet.next()) {
            Customer customer = new Customer();
            customer.setId(resultSet.getInt(1));
            customer.setName(resultSet.getString(2));
            customer.setGender(resultSet.getString(3));
            customer.setPhoneNumber(resultSet.getString(4));
            customer.setEmail(resultSet.getString(5));
            customer.setAddress(resultSet.getString(6));
            customer.setImagePath(resultSet.getString(7));

            return Optional.of(customer);
        }
        return Optional.empty();
    }

    @Override
    public List<CustomerDetails> getAllCustomers() throws SQLException, ClassNotFoundException {
        String sql ="SELECT customer_id,imagePath,full_name,COUNT(order_id),SUM(total),gender,phone_no FROM cart INNER JOIN customer ON cart.customer_id = customer.id INNER JOIN orders ON cart.order_id = orders.id GROUP BY customer_id;";
        ResultSet resultSet = CrudUtil.execute(sql);
        ArrayList<CustomerDetails> list = new ArrayList<>();
        while (resultSet.next()) {
            CustomerDetails customerDetails = new CustomerDetails(resultSet.getInt(1), resultSet.getString(2), resultSet.getString(3), resultSet.getInt(4), resultSet.getDouble(5), resultSet.getString(6), resultSet.getString(7));
            list.add(customerDetails);
        }

        return list;
    }

    @Override
    public List<Customer> getAll() throws SQLException, ClassNotFoundException {
        String sql = "SELECT * FROM customer;";
        ResultSet resultSet = CrudUtil.execute(sql);
        ArrayList<Customer> list = new ArrayList<>();
        while (resultSet.next()) {
            Customer customer = new Customer();
            customer.setId(resultSet.getInt(1));
            customer.setName(resultSet.getString(2));
            customer.setGender(resultSet.getString(3));
            customer.setPhoneNumber(resultSet.getString(4));
            customer.setEmail(resultSet.getString(5));
            customer.setAddress(resultSet.getString(6));
            customer.setImagePath(resultSet.getString(7));
            list.add(customer);
        }
        return list;
    }
}
