package com.sheffield.ewaste;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class CreateDatabase {
    //数据库地址
    private String URL =
            "jdbc:mysql://localhost:3306/eWasteDB?useUnicode=true&characterEncoding=UTF-8&useSSL=false&allowMultiQueries=true&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    //数据库用户名
    private String USER = "root";
    //数据库密码
    private String PASS = "root";
    //数据库连接
    public static Connection con;

    //构造方法
    private void CreateDatabase(){
        try {
            //加载驱动
            Class.forName("com.mysql.cj.jdbc.Driver");
            //获取链接
            con = DriverManager.getConnection(URL, USER, PASS);
            if (con != null)
                System.out.println("Create database successfully！");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //获取链接
    public static Connection getConnection(){
        if(con == null){
            new CreateDatabase();
        }
        return con;
    }

    private void execute() {
        Connection connection = getConnection();

        String sql = "CREATE TABLE Device_Owner ("
                + "user_id VARCHAR(100) PRIMARY KEY,"
                + "user_name VARCHAR(100),"
                + "password VARCHAR(100),"
                + "mail VARCHAR(100),"
                + "head_portrait VARCHAR(100),"
                + "state BOOLEAN"
                + ");"

                + "CREATE TABLE Admin ("
                + "id VARCHAR(100) PRIMARY KEY,"
                + "password VARCHAR(100),"
                + "user_management BOOLEAN,"
                + "staff_management BOOLEAN,"
                + "device_management BOOLEAN,"
                + "order_management BOOLEAN,"
                + "authority_management BOOLEAN,"
                + "page_management BOOLEAN,"
                + "statistic_management BOOLEAN"
                + ");"

                + "CREATE TABLE Staff ("
                + "id VARCHAR(100) PRIMARY KEY,"
                + "password VARCHAR(100),"
                + "user_management BOOLEAN,"
                + "staff_management BOOLEAN,"
                + "device_management BOOLEAN,"
                + "order_management BOOLEAN,"
                + "authority_management BOOLEAN,"
                + "page_management BOOLEAN,"
                + "statistic_management BOOLEAN"
                + ");"

                + "CREATE TABLE Device ("
                + "device_id VARCHAR(100) PRIMARY KEY,"
                + "user_id VARCHAR(100),"
                + "classification VARCHAR(100),"
                + "price FLOAT,"
                + "visibility BOOLEAN"
                + ");"

                + "CREATE TABLE Device_Attributes ("
                + "device_id VARCHAR(100) PRIMARY KEY,"
                + "device_type VARCHAR(100),"
                + "device_name VARCHAR(100),"
                + "brand VARCHAR(100)"
                + ");"

                + "CREATE TABLE Device_Picture ("
                + "device_id VARCHAR(100) PRIMARY KEY,"
                + "picture_id_1 VARCHAR(100),"
                + "picture_id_2 VARCHAR(100),"
                + "picture_id_3 VARCHAR(100),"
                + "picture_id_4 VARCHAR(100),"
                + "picture_id_5 VARCHAR(100),"
                + "picture_id_6 VARCHAR(100),"
                + "picture_id_7 VARCHAR(100),"
                + "picture_id_8 VARCHAR(100),"
                + "picture_id_9 VARCHAR(100)"
                + ");"

                + "CREATE TABLE `Order` ("
                + "order_id VARCHAR(100) PRIMARY KEY,"
                + "user_id VARCHAR(100),"
                + "device_id VARCHAR(100),"
                + "service_type VARCHAR(100),"
                + "order_state VARCHAR(100),"
                + "start_time DATETIME,"
                + "end_time DATETIME"
                + ");"

                + "CREATE TABLE Market_Information ("
                + "name VARCHAR(100),"
                + "brand VARCHAR(100),"
                + "type VARCHAR(100)"
                + ");";

        try{
            Statement stmt = connection.createStatement();
            stmt.executeUpdate(sql);
            System.out.println("Create table successfully！");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        CreateDatabase dbCreator = new CreateDatabase();
//        dbCreator.execute();
        dbCreator.CreateDatabase();
    }


}
