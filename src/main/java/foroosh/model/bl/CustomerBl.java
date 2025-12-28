package foroosh.model.bl;

import foroosh.model.dao.CustomerDao;
import foroosh.model.entity.Customer;
import lombok.Getter;

import java.util.Collections;
import java.util.List;

public class CustomerBl implements BusinessLogic<Customer, Long> {
    @Getter
    private final static CustomerBl instance = new CustomerBl();
    private final CustomerDao customerDao = new CustomerDao();

    private CustomerBl() {
    }

    @Override
    public void save(Customer customer) throws Exception {
        customerDao.save(customer);
    }

    @Override
    public void update(Customer customer) throws Exception {
        customerDao.update(customer);

    }

    @Override
    public void deleteById(Long id) throws Exception {
        customerDao.deleteById(id);
    }

    @Override
    public Customer findById(Long id) throws Exception {
        return customerDao.findById(id);
    }

    @Override
    public List<Customer> findAll() throws Exception {
        return customerDao.findAll();
    }
}
