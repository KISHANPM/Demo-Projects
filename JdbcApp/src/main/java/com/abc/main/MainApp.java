package com.abc.main;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.abc.util.JdbcUtil;

public class MainApp {

	private static String sql_Select_Query="select eid,ename,eage,eaddress from employee";

	public static void main(String[] args) throws SQLException {
		Connection connection=null;
		Statement statement=null;
		ResultSet resultSet=null;
		try {
			connection = JdbcUtil.getConnection();
			
			if (connection!=null) {
				 statement = connection.createStatement();
			if (statement!=null) {
				resultSet = statement.executeQuery(sql_Select_Query);
				System.out.println("Employee record on the database");
				System.out.println("================================");
				while (resultSet.next()) {
					System.out.println(resultSet.getInt(1)+"\t"+resultSet.getString(2)+"\t"+
									   resultSet.getInt(3)+"\t"+resultSet.getString(4));
					
				}
				
			}
				
			}
			
		} catch (ClassNotFoundException | SQLException e) {
			e.printStackTrace();
		}finally {
			JdbcUtil.closeResource(resultSet, statement, connection);
		}

	}

}
