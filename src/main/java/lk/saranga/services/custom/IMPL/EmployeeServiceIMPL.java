package lk.saranga.services.custom.IMPL;

import lk.saranga.dto.custom.EmployeeDto;
import lk.saranga.entity.custom.Employee;
import lk.saranga.repo.custom.EmployeeReposertory;
import lk.saranga.services.custom.EmployeeService;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class EmployeeServiceIMPL implements EmployeeService {

    private EmployeeReposertory employeeReposertory;

    public EmployeeServiceIMPL(EmployeeReposertory repo) {
        this.employeeReposertory = repo;
    }

    @Override
    public boolean save(EmployeeDto employeeDto) throws SQLException, ClassNotFoundException {
        Employee enity = convertDtoToEnity(employeeDto);
        return employeeReposertory.save(enity);
    }

    @Override
    public boolean upadte(EmployeeDto employeeDto) throws SQLException, ClassNotFoundException {
        Employee employee = convertDtoToEnity(employeeDto);
        return employeeReposertory.update(employee);
    }

    @Override
    public boolean delete(Integer integer) throws SQLException, ClassNotFoundException {
        return employeeReposertory.delete(integer);
    }

    @Override
    public Optional<EmployeeDto> search(Integer integer) throws SQLException, ClassNotFoundException {
        Optional<Employee> search = employeeReposertory.search(integer);
        EmployeeDto employeeDto = convertEntityToDto(search.get());
        return Optional.of(employeeDto);
    }

    @Override
    public List<EmployeeDto> getAll() throws SQLException, ClassNotFoundException {
        List<Employee> all = employeeReposertory.getAll();
        List<EmployeeDto> list = all.stream().map(this::convertEntityToDto).toList();
        return list;
    }

    private Employee convertDtoToEnity(EmployeeDto employeeDto) {
        return new Employee(employeeDto.getId(), employeeDto.getfName(), employeeDto.getlName(), employeeDto.getPassword(), employeeDto.getDob(), employeeDto.getEmail(),employeeDto.getPhoneNumber() ,employeeDto.getPosition(), employeeDto.getImagePath());
    }

    private EmployeeDto convertEntityToDto(Employee employee) {
        return new EmployeeDto(employee.getId(), employee.getfName(), employee.getlName(), employee.getPassword(), employee.getDob(), employee.getEmail(), employee.getPhoneNumber(),employee.getPosition(), employee.getImagePath());
    }
}
