package lk.saranga.services.custom.IMPL;

import lk.saranga.dto.custom.OrderDto;
import lk.saranga.dto.custom.PieChartItemDto;
import lk.saranga.dto.custom.ProductDto;
import lk.saranga.entity.custom.Order;
import lk.saranga.entity.custom.Product;
import lk.saranga.repo.custom.OrderReposertory;
import lk.saranga.services.custom.OrderService;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;


public class OrderServiceIMPL implements OrderService {
    private final OrderReposertory orderReposertory;

    public OrderServiceIMPL(OrderReposertory repo) {
        this.orderReposertory = repo;
    }

    @Override
    public boolean save(OrderDto orderDto) throws SQLException, ClassNotFoundException {
        return false;
    }

    @Override
    public boolean upadte(OrderDto orderDto) throws SQLException, ClassNotFoundException {
        Order entity = convertDtoToEntity(orderDto);
        return orderReposertory.update(entity);
    }

    @Override
    public boolean delete(Integer integer) throws SQLException, ClassNotFoundException {
        return false;
    }

    @Override
    public Optional<OrderDto> search(Integer integer) throws SQLException, ClassNotFoundException {
        Optional<Order> search = orderReposertory.search(integer);
        if(search.isPresent()) {
            OrderDto orderDto = convertEntityToDto(search.get());
            return Optional.of(orderDto);
        }
        return Optional.empty();
    }

    @Override
    public List<OrderDto> getAll() throws SQLException, ClassNotFoundException {
        List<Order> all = orderReposertory.getAll();
        List<OrderDto> list = all.stream().map(this::convertEntityToDto).toList();
        return list;
    }

    @Override
    public int serachOrder() throws SQLException, ClassNotFoundException {
        return orderReposertory.serachOrder();
    }

    @Override
    public boolean deleteAll() throws SQLException, ClassNotFoundException {
        return orderReposertory.deleteAll();
    }

    @Override
    public Optional<Integer> getLast() throws SQLException, ClassNotFoundException {
        return orderReposertory.getLast();
    }

    @Override
    public int serachLast() throws SQLException, ClassNotFoundException {
        return orderReposertory.searchLast();
    }

    @Override
    public boolean updateStatus(boolean status,int orderId) throws SQLException, ClassNotFoundException {
        return orderReposertory.updateStatus(status,orderId);
    }

    @Override
    public double searchPirce(String date) throws SQLException, ClassNotFoundException {
        return orderReposertory.searchPrice(date);
    }

    @Override
    public List<ProductDto> serchProduct(String date) throws SQLException, ClassNotFoundException {
        List<Product> products = orderReposertory.serchProduct(date);
        List<ProductDto> list = products.stream().map(this::convertEntityToDto).toList();
        return list;
    }

    private Order convertDtoToEntity(OrderDto orderDto) {
        return new Order(orderDto.getId(),orderDto.getTotal(),orderDto.isPlaceOrder(),orderDto.getTax(),orderDto.getDiscount());
    }

    private OrderDto convertEntityToDto(Order order) {
        return new OrderDto(order.getId(), order.getTotal(), order.isPlaceOrder(), order.getTax(), order.getDiscount());
    }

    private ProductDto convertEntityToDto(Product product) {
        ProductDto productDto = new ProductDto(product.getId(), product.getName(), product.getPrice(), product.getQuantity(), product.getCategory() ,product.getPoints(), product.getImagePath());
        return productDto;
    }
}
