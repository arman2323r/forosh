package foroosh.model.mapper;

import foroosh.model.entity.Customer;

import java.sql.ResultSet;
import java.sql.SQLException;

public class CustomerMapper {
    public static Customer map(ResultSet resultSet) throws SQLException {
        return Customer
                .builder()
                .id(resultSet.getLong("ID"))
                .name(resultSet.getString("NAME"))
                .family(resultSet.getString("FAMILY"))
                .gender(resultSet.getString("GENDER"))
                .birthDate(resultSet.getDate("BIRTHDATE").toLocalDate())
                .phoneNumber(resultSet.getString("PHONENUMBER"))
                .city(resultSet.getString("CITY"))
                .build();
    }
}
