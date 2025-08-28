package lk.saranga.repo.custom.IMPL;

import lk.saranga.entity.custom.Employee;
import lk.saranga.repo.custom.EmployeeReposertory;
import lk.saranga.util.CrudUtil;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EmployeeReposertoryIMPL implements EmployeeReposertory {

    @Override
    public boolean save(Employee employee) throws SQLException, ClassNotFoundException {
        String sql = "INSERT INTO employee (first_name, last_name, password, dob, email, phone_number, position, imagePath) VALUES (?,?,?,?,?,?,?,?);";
        return CrudUtil.execute(sql, employee.getfName(), employee.getlName(), employee.getPassword(), employee.getDob(), employee.getEmail(),employee.getPhoneNumber() ,employee.getPosition(), employee.getImagePath());
    }

    @Override
    public boolean update(Employee employee) throws SQLException, ClassNotFoundException {
        String sql = "UPDATE employee SET first_name = ?, last_name = ?, dob = ?, email = ? , phone_number = ? , position = ? WHERE id = ?;";
        return CrudUtil.execute(sql, employee.getfName(), employee.getlName(), employee.getDob(), employee.getEmail(), employee.getPhoneNumber(), employee.getPosition(), employee.getId());
    }

    @Override
    public boolean delete(Integer integer) throws SQLException, ClassNotFoundException {
        String sql = "DELETE FROM employee WHERE id = ?;";
        return CrudUtil.execute(sql, integer);
    }

    @Override
    public Optional<Employee> search(Integer integer) throws SQLException, ClassNotFoundException {
        String sql = "SELECT * FROM employee WHERE id = ?;";
        ResultSet resultSet = CrudUtil.execute(sql, integer);
        if ( resultSet.next()) {
            Employee employee = new Employee();
            employee.setId(resultSet.getInt(1));
            employee.setlName(resultSet.getString(2));
            employee.setfName(resultSet.getString(3));
            employee.setPassword(resultSet.getString(4));
            employee.setDob(resultSet.getString(5));
            employee.setEmail(resultSet.getString(6));
            employee.setPhoneNumber(resultSet.getString(7));
            employee.setPosition(resultSet.getString(8));
            employee.setImagePath(resultSet.getString(9));
            return  Optional.of(employee);
        }
        return Optional.empty();
    }

    @Override
    public List<Employee> getAll() throws SQLException, ClassNotFoundException {
        String sql = "SELECT * FROM employee;";
        ResultSet resultSet = CrudUtil.execute(sql);
        ArrayList<Employee> list = new ArrayList<>();
        while (resultSet.next()) {
            Employee employee = new Employee();
            employee.setId(resultSet.getInt(1));
            employee.setlName(resultSet.getString(2));
            employee.setfName(resultSet.getString(3));
            employee.setPassword(resultSet.getString(4));
            employee.setDob(resultSet.getString(5));
            employee.setEmail(resultSet.getString(6));
            employee.setPhoneNumber(resultSet.getString(7));
            employee.setPosition(resultSet.getString(8));
            employee.setImagePath(resultSet.getString(9));
            list.add(employee);
        }

        return list;
    }
}
