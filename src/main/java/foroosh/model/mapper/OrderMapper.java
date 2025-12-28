package foroosh.model.mapper;

import foroosh.model.entity.Customer;
import foroosh.model.entity.Order;
import foroosh.model.entity.Product;

import java.sql.ResultSet;
import java.sql.SQLException;

public class OrderMapper {
    public static Order map(ResultSet resultSet) throws SQLException {
        return Order
                .builder()
                .id(resultSet.getLong("ID"))
                .customer( Customer.builder().id(resultSet.getLong("CUSTOMERID"))
                                             .name(resultSet.getString("CUSTOMER_NAME"))
                                             .family(resultSet.getString("CUSTOMER_FAMILY")).build())
                .product(Product.builder().id(resultSet.getLong("PRODUCTID"))
                                          .name(resultSet.getString("PRODUCT_NAME")).build())
                .quantity(resultSet.getInt("QUANTITY"))
                .dateTime(resultSet.getDate("CREATE_DATE").toLocalDate())
                .build();
    }
}
