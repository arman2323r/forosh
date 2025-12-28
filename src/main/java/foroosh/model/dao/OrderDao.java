package foroosh.model.dao;

import foroosh.model.entity.Customer;
import foroosh.model.entity.Order;
import foroosh.model.mapper.CustomerMapper;
import foroosh.model.mapper.OrderMapper;
import foroosh.model.utils.ConnectionProvider;
import foroosh.model.utils.SqlCommands;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class OrderDao implements DataAccessObject<Order, Long> {

    @Override
    public void save(Order order) throws Exception {
        try (Connection connection = ConnectionProvider.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SqlCommands.Order.ORDER_INSERT)
        ) {
           order.setId(ConnectionProvider.getInstance().getNextId("ORDER_SEQ"));
            preparedStatement.setLong(1, order.getId());
            preparedStatement.setLong(2, order.getCustomer().getId());
            preparedStatement.setLong(3, order.getProduct().getId());
            preparedStatement.setInt(4, order.getQuantity());
            preparedStatement.setDate(5,java.sql.Date.valueOf(order.getDateTime()));
            preparedStatement.execute();
        }
    }

    @Override
    public void update(Order order) throws Exception {
        try (Connection connection = ConnectionProvider.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SqlCommands.Order.ORDER_UPDATE)
        ) {
            preparedStatement.setLong(1, order.getCustomer().getId());
            preparedStatement.setLong(2, order.getProduct().getId());
            preparedStatement.setInt(3, order.getQuantity());
            preparedStatement.setDate(4,java.sql.Date.valueOf(order.getDateTime()));
            preparedStatement.setLong(5, order.getId());
            preparedStatement.execute();
        }
    }

    @Override
    public void deleteById(Long id) throws Exception {
        try (Connection connection = ConnectionProvider.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SqlCommands.Order.ORDER_DELETE)
        ) {
            preparedStatement.setLong(1, id);
            preparedStatement.execute();
        }

    }

    @Override
    public Order findById(Long id) throws Exception {
        try (Connection connection = ConnectionProvider.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SqlCommands.Order.ORDER_SELECT_BY_ID)
        ) {
            preparedStatement.setLong(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                return OrderMapper.map(resultSet);
            }
        }
        return null;
    }

    @Override
    public List<Order> findAll() throws Exception {
        List<Order>orders = new ArrayList<>();
        try (Connection connection = ConnectionProvider.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SqlCommands.Order.ORDER_SELECT_ALL)
        ) {
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Order order = OrderMapper.map(resultSet);
                orders.add(order);
            }
        }
        return orders;
    }
    }
