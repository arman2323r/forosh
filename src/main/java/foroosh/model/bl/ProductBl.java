package foroosh.model.bl;

import foroosh.model.dao.ProductDao;
import foroosh.model.entity.Customer;
import foroosh.model.entity.Product;
import lombok.Getter;

import java.util.Collections;
import java.util.List;

public class ProductBl implements BusinessLogic<Product, Long> {
    @Getter
    private final static ProductBl instance = new ProductBl();
    private final ProductDao productDao = new ProductDao();

    private ProductBl() {
    }

    @Override
    public void save(Product product) throws Exception {
        productDao.save(product);
    }

    @Override
    public void update(Product product) throws Exception {
        productDao.update(product);
    }

    @Override
    public void deleteById(Long id) throws Exception {
        productDao.deleteById(id);

    }

    @Override
    public Product findById(Long id) throws Exception {
        return productDao.findById(id);
    }

    @Override
    public List<Product> findAll() throws Exception {
        return productDao.findAll();
    }
}



