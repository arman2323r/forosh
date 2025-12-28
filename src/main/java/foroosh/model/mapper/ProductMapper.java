package foroosh.model.mapper;

import foroosh.model.entity.Product;

import java.sql.ResultSet;
import java.sql.SQLException;

public class ProductMapper {
    public static Product map(ResultSet resultSet) throws SQLException {
    return Product
            .builder()
            .id(resultSet.getLong("ID"))
            .name(resultSet.getString("NAME"))
            .brand(resultSet.getString("BRAND"))
            .serialNumber(resultSet.getString("SERIALNUMBER"))
            .description(resultSet.getString("DESCRIPTION"))
            .price(resultSet.getDouble("PRICE"))
            .quantity(resultSet.getInt("QUANTITY"))
            .build();
}
}
