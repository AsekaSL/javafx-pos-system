package lk.saranga.services.custom;

import lk.saranga.dto.custom.ProductDto;
import lk.saranga.services.CrudServices;

import java.sql.SQLException;
import java.util.List;

public interface ProductService extends CrudServices<ProductDto, Integer> {
    public int getLastProduct() throws SQLException, ClassNotFoundException;
    public List<ProductDto> getWildCard(String name) throws SQLException, ClassNotFoundException;
    public boolean upateQuantity(List<ProductDto> productDtos) throws SQLException, ClassNotFoundException;
}
