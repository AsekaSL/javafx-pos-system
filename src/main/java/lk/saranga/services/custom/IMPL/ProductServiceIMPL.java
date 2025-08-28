package lk.saranga.services.custom.IMPL;

import lk.saranga.dto.custom.ProductDto;
import lk.saranga.entity.custom.Product;
import lk.saranga.repo.custom.IMPL.ProductRepoIMPL;
import lk.saranga.repo.custom.ProdctReposertory;
import lk.saranga.services.custom.ProductService;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class ProductServiceIMPL implements ProductService {

    private final ProdctReposertory productRepoIMPL;

    public ProductServiceIMPL(ProdctReposertory repo) {
        this.productRepoIMPL = repo;
    }

    @Override
    public boolean save(ProductDto productDto) throws SQLException, ClassNotFoundException {
        Product entity = convertDtoToProduct(productDto);
        return productRepoIMPL.save(entity);
    }

    @Override
    public boolean upadte(ProductDto productDto) throws SQLException, ClassNotFoundException {
        Product entity = convertDtoToProduct(productDto);
        return productRepoIMPL.update(entity);
    }

    @Override
    public boolean delete(Integer integer) throws SQLException, ClassNotFoundException {
        return productRepoIMPL.delete(integer);
    }

    @Override
    public Optional<ProductDto> search(Integer integer) throws SQLException, ClassNotFoundException {
        Optional<Product> search = productRepoIMPL.search(integer);
        if(search.isPresent()) {
            ProductDto productDto = convertEntityToDto(search.get());
            return Optional.of(productDto);
        }
        return Optional.empty();
    }

    @Override
    public List<ProductDto> getAll() throws SQLException, ClassNotFoundException {
        List<Product> list = productRepoIMPL.getAll();
        List<ProductDto> list1 = list.stream().map(this::convertEntityToDto).toList();
        return list1;
    }

    @Override
    public int getLastProduct() throws SQLException, ClassNotFoundException {
        return productRepoIMPL.getLastItem();
    }

    @Override
    public List<ProductDto> getWildCard(String name) throws SQLException, ClassNotFoundException {
        List<Product> list = productRepoIMPL.getWildCard(name);
       return list.stream().map(this::convertEntityToDto).toList();
    }

    @Override
    public boolean upateQuantity(List<ProductDto> productDtos) throws SQLException, ClassNotFoundException {
        List<Product> list = productDtos.stream().map(this::convertDtoToProduct).toList();
        return productRepoIMPL.updateQuantity(list);
    }

    private Product convertDtoToProduct(ProductDto productDto) {
        Product product = new Product(productDto.getId(), productDto.getName(), productDto.getPrice(),productDto.getQuantity(), productDto.getCategory(), productDto.getPoints(),productDto.getImagePath());
        return product;
    }

    private ProductDto convertEntityToDto(Product product) {
        ProductDto productDto = new ProductDto(product.getId(), product.getName(), product.getPrice(), product.getQuantity(), product.getCategory() ,product.getPoints(), product.getImagePath());
        return productDto;
    }
}
