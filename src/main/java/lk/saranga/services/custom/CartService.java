package lk.saranga.services.custom;

import lk.saranga.dto.custom.CartDto;
import lk.saranga.dto.custom.LineChartDetailDto;
import lk.saranga.dto.custom.PieChartItemDto;
import lk.saranga.dto.custom.ProductDto;
import lk.saranga.entity.custom.LineChartDetail;
import lk.saranga.entity.custom.Product;
import lk.saranga.services.CrudServices;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public interface CartService extends CrudServices<CartDto, Integer> {
    public Optional<CartDto> serachByProductId(int productId, int orderId) throws SQLException, ClassNotFoundException;
    public boolean newSave(CartDto cartDto) throws SQLException, ClassNotFoundException;
    public List<ProductDto> getAllCart() throws SQLException, ClassNotFoundException;
    public boolean deleteAll() throws SQLException,ClassNotFoundException;
    public boolean updateQuantity(int id, int quantity) throws SQLException, ClassNotFoundException;
    public Optional<Integer> getAllprice(int orderId) throws SQLException, ClassNotFoundException;
    public boolean updateCustomer(int orderId, int cusId) throws SQLException, ClassNotFoundException;
    public  List<PieChartItemDto> getPieChartDetails(String date) throws SQLException, ClassNotFoundException;
    public List<LineChartDetailDto> getLineChartDetails() throws SQLException, ClassNotFoundException;
    public List<ProductDto> getAllProducts(int orderId) throws SQLException, ClassNotFoundException;
}
