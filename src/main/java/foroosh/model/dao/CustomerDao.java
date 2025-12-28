package foroosh.model.dao;

import foroosh.model.entity.Customer;
import foroosh.model.mapper.CustomerMapper;
import foroosh.model.utils.ConnectionProvider;
import foroosh.model.utils.SqlCommands;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CustomerDao implements DataAccessObject<Customer , Long> {
    @Override
    public void save(Customer customer) throws Exception {
        Object SqlCommands;
        try (Connection connection = ConnectionProvider.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(foroosh.model.utils.SqlCommands.Customer.CUSTOMER_INSERT)
        ) {
            customer.setId(ConnectionProvider.getInstance().getNextId("CUSTOMER_SEQ"));
            preparedStatement.setLong(1, customer.getId());
            preparedStatement.setString(2, customer.getName());
            preparedStatement.setString(3, customer.getFamily());
            preparedStatement.setDate(4,java.sql.Date.valueOf(customer.getBirthDate()));
            preparedStatement.setString(5, customer.getPhoneNumber());
            preparedStatement.setString(6, customer.getGender());
            preparedStatement.setString(7, customer.getCity());
            preparedStatement.execute();
        }

    }

    @Override
    public void update(Customer customer) throws Exception {
        try (Connection connection = ConnectionProvider.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SqlCommands.Customer.CUSTOMER_UPDATE)
        ) {
            preparedStatement.setString(1, customer.getName());
            preparedStatement.setString(2, customer.getFamily());
            preparedStatement.setDate(3, java.sql.Date.valueOf(customer.getBirthDate()));
            preparedStatement.setString(4, customer.getPhoneNumber());
            preparedStatement.setString(5, customer.getGender());
            preparedStatement.setString(6, customer.getCity());
            preparedStatement.setLong(7, customer.getId());
            preparedStatement.execute();
        }


    }

    @Override
    public void deleteById(Long id) throws Exception {
        try (Connection connection = ConnectionProvider.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SqlCommands.Customer.CUSTOMER_DELETE)
        ) {
            preparedStatement.setLong(1, id);
            preparedStatement.execute();
        }
    }



    @Override
    public Customer findById(Long id) throws Exception {
        try (Connection connection = ConnectionProvider.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SqlCommands.Customer.CUSTOMER_SELECT_BY_ID)
        ) {
            preparedStatement.setLong(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            if (resultSet.next()) {
                return CustomerMapper.map(resultSet);
            }
        }
        return null;
    }

    @Override
    public List<Customer> findAll() throws Exception {
        List<Customer >customers = new ArrayList<>();
        try (Connection connection = ConnectionProvider.getInstance().getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(SqlCommands.Customer.CUSTOMER_SELECT_ALL)
        ) {
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()) {
                Customer customer = CustomerMapper.map(resultSet);
                customers.add(customer);
            }
        }
        return customers;
    }
}