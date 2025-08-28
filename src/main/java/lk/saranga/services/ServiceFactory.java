package lk.saranga.services;

import lk.saranga.repo.RepoFactory;
import lk.saranga.repo.RepoTypes;
import lk.saranga.repo.custom.ProdctReposertory;
import lk.saranga.services.custom.*;
import lk.saranga.services.custom.IMPL.*;

public class ServiceFactory {
    private final RepoFactory repoFactory = RepoFactory.getInstance();
    private final static ServiceFactory instance = new ServiceFactory();

    private final ProductService productService;
    private final CustomerService customerService;
    private final EmployeeService employeeService;
    private final CartService cartService;
    private final OrderService orderService;

    private ServiceFactory() {
        this.productService = new ProductServiceIMPL(repoFactory.getRepo(RepoTypes.PRODUCT_REPO));
        this.customerService = new CustomerServiceIMPL(repoFactory.getRepo(RepoTypes.CUSTOMER_REPO));
        this.employeeService = new EmployeeServiceIMPL(repoFactory.getRepo(RepoTypes.EMPLOYEE_REPO));
        this.cartService = new CartServiceIMPL(repoFactory.getRepo(RepoTypes.CART_REPO), repoFactory.getRepo(RepoTypes.ORDER_REPO));
        this.orderService = new OrderServiceIMPL(repoFactory.getRepo(RepoTypes.ORDER_REPO));
    }

    public static ServiceFactory getInstance() {
        return instance;
    }

    public <T>T getService(ServiceTypes types) {
        switch (types) {
            case PRODUCT_SERVICE:
                return (T) productService;
            case CUSTOMER_SERVICE:
                return (T) customerService;
            case EMPLOYEE_SERVICE:
                return (T) employeeService;
            case CART_SERVICE:
                return (T) cartService;
            case ORDER_SERVICE:
                return (T) orderService;
            default:
                return null;
        }
    }
}
