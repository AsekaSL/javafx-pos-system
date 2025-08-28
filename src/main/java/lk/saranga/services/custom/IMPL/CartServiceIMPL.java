package lk.saranga.services.custom.IMPL;

import lk.saranga.dto.custom.*;
import lk.saranga.entity.custom.*;
import lk.saranga.repo.custom.CartReposertory;
import lk.saranga.repo.custom.OrderReposertory;
import lk.saranga.services.custom.CartService;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

public class CartServiceIMPL implements CartService {

    private final CartReposertory cartReposertory;
    private final OrderReposertory orderReposertory;

    public CartServiceIMPL(CartReposertory repo, OrderReposertory order) {
        this.cartReposertory = repo;
        this.orderReposertory = order;
    }

    @Override
    public boolean save(CartDto cartDto) throws SQLException, ClassNotFoundException {
        Cart entity = convertDtoToEntity(cartDto);
        return cartReposertory.save(entity);
    }

    @Override
    public boolean upadte(CartDto cartDto) throws SQLException, ClassNotFoundException {
        Cart cart = convertDtoToEntity(cartDto);
        return cartReposertory.update(cart);
    }

    @Override
    public boolean delete(Integer integer) throws SQLException, ClassNotFoundException {
        return cartReposertory.delete(integer);
    }

    @Override
    public Optional<CartDto> search(Integer integer) throws SQLException, ClassNotFoundException {
        return Optional.empty();
    }

    @Override
    public List<CartDto> getAll() throws SQLException, ClassNotFoundException {
        return List.of();
    }

    private Cart convertDtoToEntity(CartDto cartDto) {
        Cart cart = new Cart(cartDto.getId(), cartDto.getOrderId(), cartDto.getCustomerId(), cartDto.getProductId(), cartDto.getQuantity());
        return cart;
    }

    private Order createOrder(Cart cart) {
        Order order = new Order(cart.getOrderId(), 0, false, 0,0);
        return order;
    }

    @Override
    public Optional<CartDto> serachByProductId(int productId, int orderId) throws SQLException, ClassNotFoundException {
        Optional<Cart> cart = cartReposertory.serachByProductId(productId, orderId);
        if (cart.isPresent()) {
            Cart cart1 = cart.get();
            CartDto cartDto = convertEntityToDto(cart1);
            return Optional.of(cartDto);
        }
        return Optional.empty();
    }

    @Override
    public boolean newSave(CartDto cartDto) throws SQLException, ClassNotFoundException {
        Cart entity = convertDtoToEntity(cartDto);
        Order order = createOrder(entity);
        boolean isSaved = orderReposertory.save(order);
        if (isSaved) {
            return cartReposertory.save(entity);
        }else {
            return isSaved;
        }
    }

    @Override
    public List<ProductDto> getAllCart() throws SQLException, ClassNotFoundException {
        List<Product> list = cartReposertory.getAllCart();
        List<ProductDto> list1 = list.stream().map(this::convertEntityToDto).toList();
        return list1;
    }

    @Override
    public boolean deleteAll() throws SQLException, ClassNotFoundException {
        return cartReposertory.deleteAll();
    }

    @Override
    public boolean updateQuantity(int id, int quantity) throws SQLException, ClassNotFoundException {
        return cartReposertory.updateQuantity(id,quantity);
    }

    @Override
    public Optional<Integer> getAllprice(int orderId) throws SQLException, ClassNotFoundException {
        return cartReposertory.getAllprice(orderId);
    }

    @Override
    public boolean updateCustomer(int orderId, int cusId) throws SQLException, ClassNotFoundException {
        return cartReposertory.updateCustomer(orderId,cusId);
    }

    @Override
    public List<PieChartItemDto> getPieChartDetails(String date) throws SQLException, ClassNotFoundException {
        List<PieCartItem> list = cartReposertory.getPieChartDetails(date);
        List<PieChartItemDto> dtoList = list.stream().map(this::convertEntityToDto).toList();
        return dtoList;
    }

    @Override
    public List<LineChartDetailDto> getLineChartDetails() throws SQLException, ClassNotFoundException {
        List<LineChartDetail> list = cartReposertory.getLineChartDetails();
        List<LineChartDetailDto> list1 = list.stream().map(this::converDtoToEntity).toList();
        return list1;
    }

    @Override
    public List<ProductDto> getAllProducts(int orderId) throws SQLException, ClassNotFoundException {
        List<Product> list = cartReposertory.getAllProducts(orderId);
        List<ProductDto> list1 = list.stream().map(this::convertToDto).toList();
        return list1;
    }


    private ProductDto convertToDto(Product product) {
        ProductDto dto = new ProductDto();
        dto.setImagePath(product.getImagePath());
        dto.setName(product.getName());
        dto.setQuantity(product.getQuantity());
        dto.setPrice(product.getPrice());
        return dto;
    }


    private CartDto convertEntityToDto(Cart cart) {
        CartDto cartDto = new CartDto(cart.getId(), cart.getOrderId(), cart.getCustomerId(), cart.getProductId(), cart.getQuantity());
        return cartDto;
    }

    private ProductDto convertEntityToDto(Product product) {
        return new ProductDto(product.getId(), product.getName(), product.getPrice(), product.getQuantity(), product.getCategory(), product.getPoints(), product.getImagePath());
    }

    private PieChartItemDto convertEntityToDto(PieCartItem pieCartItem) {
        return new PieChartItemDto(pieCartItem.getCategory(),pieCartItem.getQuantity());
    }
    private LineChartDetailDto converDtoToEntity(LineChartDetail lineChartDetail ) {
        return new LineChartDetailDto(lineChartDetail.getNumProduct(), lineChartDetail.getTotPrice());
    }
}
