package lk.saranga.services.custom;

import lk.saranga.dto.custom.CustomerDetailsDto;
import lk.saranga.dto.custom.CustomerDto;
import lk.saranga.services.CrudServices;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface CustomerService extends CrudServices<CustomerDto, Integer> {
    public Optional<CustomerDto> getLastCustomer() throws SQLException, ClassNotFoundException;
    public List<CustomerDetailsDto> getCustomerDetails() throws SQLException,ClassNotFoundException;
}
