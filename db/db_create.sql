///////  Oracle scripts //////



create table JAVASE.CUSTOMER
(
    ID          NUMBER,
    NAME        NVARCHAR2(100),
    FAMILY      NVARCHAR2(200),
    BIRTHDATE   DATE,
    PHONENUMBER CHAR(12),
    GENDER      VARCHAR2(10),
    CITY        VARCHAR2(15)
)
/



create table JAVASE.PRODUCT
(
    ID           NUMBER,
    NAME         NVARCHAR2(100),
    BRAND        NVARCHAR2(100),
    SERIALNUMBER NVARCHAR2(50),
    DESCRIPTION  NVARCHAR2(300),
    PRICE        NUMBER(18),
    QUANTITY     NUMBER
)
/



create table JAVASE.SALE_ORDER
(
    ID          NUMBER,
    CUSTOMERID  NUMBER,
    PRODUCTID   NUMBER,
    QUANTITY    NUMBER,
    CREATE_DATE DATE
)
/



create sequence JAVASE.CUSTOMER_SEQ
    maxvalue 99999999
/



create sequence JAVASE.ORDER_SEQ
    maxvalue 99999999
/



create sequence JAVASE.PRODUCT_SEQ
    maxvalue 99999999
/


