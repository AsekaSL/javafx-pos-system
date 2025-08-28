package lk.saranga.repo;

import lk.saranga.repo.custom.*;
import lk.saranga.repo.custom.IMPL.*;

public class RepoFactory {
    private static final RepoFactory instance = new RepoFactory();

    private final ProdctReposertory prodctReposertory;
    private final CustomerReposertory customerReposertory;
    private final EmployeeReposertory employeeReposertory;
    private final CartReposertory cartReposertory;
    private final OrderReposertory orderReposertory;

    private RepoFactory() {
        this.prodctReposertory = new ProductRepoIMPL();
        this.customerReposertory = new CustomerReposertoryIMPL();
        this.employeeReposertory = new EmployeeReposertoryIMPL();
        this.cartReposertory = new CartReposertoryIMPL();
        this.orderReposertory = new OrderReposertoryIMPL();
    }

    public static RepoFactory getInstance() {
        return instance;
    }

    public <T extends CrudReposertory>T getRepo(RepoTypes types) {
        switch (types) {
            case PRODUCT_REPO:
                return (T) prodctReposertory;
            case CUSTOMER_REPO:
                return (T) customerReposertory;
            case EMPLOYEE_REPO:
                return (T) employeeReposertory;
            case CART_REPO:
                return (T) cartReposertory;
            case ORDER_REPO:
                return (T) orderReposertory;
            default:
                return null;
        }
    }
}
