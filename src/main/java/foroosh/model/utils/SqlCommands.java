package foroosh.model.utils;

public class SqlCommands {
    public static class Customer{
        public final static String CUSTOMER_INSERT = "INSERT INTO CUSTOMER VALUES (?,?,?,?,?,?,?)";
        public final static String CUSTOMER_UPDATE = "UPDATE CUSTOMER SET NAME=?, FAMILY=? , BIRTHDATE=?, PHONENUMBER=?  , GENDER=? , CITY=?  WHERE ID=?";
        public final static String CUSTOMER_DELETE = "DELETE FROM CUSTOMER WHERE ID=?";
        public final static String CUSTOMER_SELECT_BY_ID = "SELECT ID , NAME , FAMILY ,BIRTHDATE, PHONENUMBER , GENDER , CITY  FROM CUSTOMER WHERE ID=?";
        public final static String CUSTOMER_SELECT_ALL = "SELECT ID, NAME, FAMILY , BIRTHDATE ,PHONENUMBER , GENDER , CITY  FROM CUSTOMER";
    }

    public static class Product {
        public final static String PRODUCT_INSERT = "INSERT INTO PRODUCT VALUES (?,?,?,?,?,?,?)";
        public final static String PRODUCT_UPDATE = "UPDATE PRODUCT SET NAME=?, BRAND=?, SERIALNUMBER=?,DESCRIPTION=? , PRICE=?, QUANTITY=?   WHERE ID=?";
        public final static String PRODUCT_DELETE = "DELETE FROM PRODUCT WHERE ID=?";
        public final static String PRODUCT_SELECT_ALL = "SELECT ID, NAME, BRAND, SERIALNUMBER, DESCRIPTION, PRICE, QUANTITY FROM PRODUCT";
        public final static String PRODUCT_SELECT_BY_ID = "SELECT ID, NAME, BRAND, SERIALNUMBER, DESCRIPTION, PRICE, QUANTITY FROM PRODUCT WHERE ID=?";
    }

    public static class Order{
        public final static String ORDER_INSERT = "INSERT INTO SALE_ORDER VALUES (?,?,?,?,?)";
        public final static String ORDER_UPDATE = "UPDATE SALE_ORDER SET CUSTOMERID=?, PRODUCTID=?, QUANTITY=?, CREATE_DATE=?  WHERE ID=?";
        public final static String ORDER_DELETE = "DELETE FROM SALE_ORDER WHERE ID=?";
        public final static String ORDER_SELECT_ALL = "SELECT SALE_ORDER.ID, SALE_ORDER.CUSTOMERID, SALE_ORDER.PRODUCTID , SALE_ORDER.QUANTITY , SALE_ORDER.CREATE_DATE , CUSTOMER.NAME AS CUSTOMER_NAME, CUSTOMER.FAMILY AS CUSTOMER_FAMILY , PRODUCT.NAME AS PRODUCT_NAME  FROM SALE_ORDER" +
                                                        "    INNER JOIN CUSTOMER ON SALE_ORDER.CUSTOMERID = CUSTOMER.ID" +
                                                        "    INNER JOIN PRODUCT ON SALE_ORDER.PRODUCTID = PRODUCT.ID";
        public final static String ORDER_SELECT_BY_ID = "SELECT ID, CUSTOMERID, PRODUCTID , QUANTITY , CREATE_DATE  FROM SALE_ORDER";

    }
}
