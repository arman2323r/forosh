package foroosh.model.bl;

import foroosh.model.dao.CustomerDao;
import foroosh.model.dao.OrderDao;
import foroosh.model.entity.Customer;
import foroosh.model.entity.Order;
import lombok.Getter;

import java.util.Collections;
import java.util.List;

public class OrderBl implements BusinessLogic<Order, Long> {
    @Getter
    private final static OrderBl instance = new OrderBl();
    private final OrderDao orderDao = new OrderDao();

    @Override
    public void save(Order order) throws Exception {
        orderDao.save(order);
    }

    @Override
    public void update(Order order) throws Exception {
        orderDao.update(order);

    }

    @Override
    public void deleteById(Long id) throws Exception {
        orderDao.deleteById(id);

    }

    @Override
    public Order findById(Long id) throws Exception {
        return orderDao.findById(id);
    }

    @Override
    public List<Order> findAll() throws Exception {
        return orderDao.findAll();
    }
}
