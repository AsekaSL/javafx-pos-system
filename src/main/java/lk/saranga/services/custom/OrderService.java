package lk.saranga.services.custom;

import lk.saranga.dto.custom.OrderDto;
import lk.saranga.dto.custom.PieChartItemDto;
import lk.saranga.dto.custom.ProductDto;
import lk.saranga.services.CrudServices;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface OrderService extends CrudServices<OrderDto, Integer> {
    public int serachOrder() throws SQLException, ClassNotFoundException;
    public boolean deleteAll() throws SQLException, ClassNotFoundException;
    public Optional<Integer> getLast() throws SQLException, ClassNotFoundException;
    public int serachLast() throws SQLException,ClassNotFoundException;
    public boolean updateStatus(boolean status,int orderId) throws SQLException, ClassNotFoundException;
    public double searchPirce(String date) throws SQLException, ClassNotFoundException;
    public List<ProductDto> serchProduct(String date) throws SQLException, ClassNotFoundException;

}
