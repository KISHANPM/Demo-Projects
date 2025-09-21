package com.abc.util;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Properties;

public class JdbcUtil {
	
	public static Connection getConnection() throws SQLException, ClassNotFoundException {
		Properties properties = loadProperties();
		Class.forName(properties.getProperty("driverClassName"));
		Connection connection = DriverManager.getConnection(properties.getProperty("url"), properties.getProperty("username"), 
				properties.getProperty("password"));
		return connection;
	}
	public static Properties loadProperties() {
		Properties properties = null;
		try {
			ClassLoader loader = Thread.currentThread().getContextClassLoader();
			InputStream resourceAsStream = loader.getResourceAsStream("jdbc.properties");
			
			 properties = new Properties();
			 properties.load(resourceAsStream);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return properties;
		
	}
	
	public  static void closeResource( ResultSet resultSet,Statement statement,Connection connection) throws SQLException {
		if (resultSet!=null) {
			resultSet.close();
			}
		if (statement!=null) {
			statement.close();
			}
		if (connection!=null) {
			connection.close();
			}
		
	}
	

}
