package lk.saranga.repo.custom;

import lk.saranga.entity.custom.Customer;
import lk.saranga.entity.custom.CustomerDetails;
import lk.saranga.repo.CrudReposertory;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface CustomerReposertory extends CrudReposertory<Customer, Integer> {
    public Optional<Customer> getLastCustomer() throws SQLException, ClassNotFoundException;
    public List<CustomerDetails> getAllCustomers() throws SQLException,ClassNotFoundException;
}
