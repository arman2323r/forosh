package foroosh.model.dao;

import foroosh.model.entity.Customer;
import foroosh.model.entity.Product;
import foroosh.model.mapper.ProductMapper;
import foroosh.model.utils.ConnectionProvider;
import foroosh.model.utils.SqlCommands;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProductDao implements DataAccessObject<Product, Long> {
    @Override
    public void save(Product product) throws Exception {
        try(Connection connection = ConnectionProvider.getInstance().getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(SqlCommands.Product.PRODUCT_INSERT)
        ){
            product.setId(ConnectionProvider.getInstance().getNextId("PRODUCT_SEQ"));
            preparedStatement.setLong(1, product.getId());
            preparedStatement.setString(2, product.getName());
            preparedStatement.setString(3, product.getBrand());
            preparedStatement.setString(4, product.getSerialNumber());
            preparedStatement.setString(5, product.getDescription());
            preparedStatement.setDouble(6, product.getPrice());
            preparedStatement.setInt(7, product.getQuantity());
            preparedStatement.execute();
        }
    }

    @Override
    public void update(Product product) throws Exception {
        try(Connection connection = ConnectionProvider.getInstance().getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(SqlCommands.Product.PRODUCT_UPDATE)
        ){
            preparedStatement.setString(1, product.getName());
            preparedStatement.setString(2, product.getBrand());
            preparedStatement.setString(3, product.getSerialNumber());
            preparedStatement.setString(4, product.getDescription());
            preparedStatement.setDouble(5, product.getPrice());
            preparedStatement.setInt(6, product.getQuantity());
            preparedStatement.setLong(7, product.getId());
            preparedStatement.execute();
        }
    }

    @Override
    public void deleteById(Long id) throws Exception {
        try(Connection connection = ConnectionProvider.getInstance().getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(SqlCommands.Product.PRODUCT_DELETE)
        ){
            preparedStatement.setLong(1, id);
            preparedStatement.execute();
        }
    }



    @Override
    public Product findById(Long id) throws Exception {
        try(Connection connection = ConnectionProvider.getInstance().getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(SqlCommands.Product.PRODUCT_SELECT_BY_ID)
        ){
            preparedStatement.setLong(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();
            if(resultSet.next()){
                return ProductMapper.map(resultSet);
            }
        }
        return null;
    }


    @Override
    public List<Product> findAll() throws Exception {
        List<Product>  products = new ArrayList<>();
        try(Connection connection = ConnectionProvider.getInstance().getConnection();
            PreparedStatement preparedStatement = connection.prepareStatement(SqlCommands.Product.PRODUCT_SELECT_ALL)
        ){
            ResultSet resultSet = preparedStatement.executeQuery();
            while (resultSet.next()){
                Product product = ProductMapper.map(resultSet);
                products.add(product);
            }
        }
        return products;
    }
}

