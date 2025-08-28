package lk.saranga.services.custom.IMPL;

import lk.saranga.dto.custom.CustomerDetailsDto;
import lk.saranga.dto.custom.CustomerDto;
import lk.saranga.entity.custom.Customer;
import lk.saranga.entity.custom.CustomerDetails;
import lk.saranga.repo.custom.CustomerReposertory;
import lk.saranga.services.custom.CustomerService;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class CustomerServiceIMPL implements CustomerService {

    private final CustomerReposertory customerReposertory;

    public CustomerServiceIMPL(CustomerReposertory repo) {
        customerReposertory = repo;
    }

    @Override
    public boolean save(CustomerDto customerDto) throws SQLException, ClassNotFoundException {
        Customer entity = convertDtoToEntity(customerDto);
        return customerReposertory.save(entity);
    }

    @Override
    public boolean upadte(CustomerDto customerDto) throws SQLException, ClassNotFoundException {
        Customer entity = convertDtoToEntity(customerDto);
        return customerReposertory.update(entity);
    }

    @Override
    public boolean delete(Integer integer) throws SQLException, ClassNotFoundException {
        return customerReposertory.delete(integer);
    }

    @Override
    public Optional<CustomerDto> search(Integer integer) throws SQLException, ClassNotFoundException {
        Optional<Customer> search = customerReposertory.search(integer);
        if(search.isPresent()) {
            CustomerDto customerDto = convertEntityToDto(search.get());
            return Optional.of(customerDto);
        }
        return Optional.empty();
    }

    @Override
    public List<CustomerDto> getAll() throws SQLException, ClassNotFoundException {
        List<Customer> list = customerReposertory.getAll();
        List<CustomerDto> customerDtos = list.stream().map(this::convertEntityToDto).toList();
        return customerDtos;
    }

    @Override
    public Optional<CustomerDto> getLastCustomer() throws SQLException, ClassNotFoundException {
        Optional<Customer> lastCustomer = customerReposertory.getLastCustomer();
        if(lastCustomer.isPresent()) {
            CustomerDto customerDto = convertEntityToDto(lastCustomer.get());
            return Optional.of(customerDto);
        }
        return Optional.empty();
    }

    @Override
    public List<CustomerDetailsDto> getCustomerDetails() throws SQLException, ClassNotFoundException {
        List<CustomerDetails> list = customerReposertory.getAllCustomers();
        List<CustomerDetailsDto> list1 = list.stream().map(this::convertEntityToDto).toList();
        return list1;
    }

    public CustomerDetailsDto convertEntityToDto(CustomerDetails customerDetails) {
        CustomerDetailsDto customerDetailsDto = new CustomerDetailsDto(customerDetails.getId(), customerDetails.getImagePath(), customerDetails.getName(), customerDetails.getOrders(), customerDetails.getSpend(), customerDetails.getGender(), customerDetails.getPhoneNumber());
        return customerDetailsDto;
    }

    private Customer convertDtoToEntity(CustomerDto customerDto) {
        Customer customer = new Customer(customerDto.getId(), customerDto.getName(), customerDto.getGender(), customerDto.getPhoneNumber(), customerDto.getEmail(), customerDto.getAddress(), customerDto.getImagePath());
        return customer;
    }

    private CustomerDto convertEntityToDto(Customer customer) {
        CustomerDto customerDto = new CustomerDto(customer.getId(), customer.getName(), customer.getGender(), customer.getPhoneNumber(), customer.getEmail(), customer.getAddress(), customer.getImagePath());
        return customerDto;
    }
}
