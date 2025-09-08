package com.jdbc.pakage;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.mysql.cj.xdevapi.PreparableStatement;

public class JdbcExample1 {
	static Connection cn;
	static String url ="jdbc:mysql://localhost:3306/test";
	static String username="root";
	static String password="1234";
	static PreparedStatement pst = null;
	static ResultSet rs = null;
	static String insertCommand = "INSERT INTO product VALUES(?,?,?)";
	static String selectCommand = "SELECT * FROM product";
	static String updateCommand = "UPDATE product SET prodname=?, price=? WHERE prodcode=?";
	static String deleteCommand = "DELETE FROM product WHERE prodcode=? ";
public static void main(String[] args) {
	try {
		cn = DriverManager.getConnection(url,username,password);
	} catch (SQLException e) {
		System.out.println("exception caught :" +e.getMessage());
	}
	//addRecord();
	showAllRecord();
	//updateRecord();
	//deleteRecord();
}
public static void addRecord() {
	
	try {
		pst = cn.prepareStatement(insertCommand);
		pst.setInt(1, 101);
		pst.setString(2, "S25");
		pst.setDouble(3, 3000.00);
	    pst.executeUpdate();
	    //second record
	    pst.setInt(1, 102);
		pst.setString(2, "Iphone");
		pst.setDouble(3, 3200.00);
		pst.executeUpdate();
		//third record
		pst.setInt(1, 103);
		pst.setString(2, "oppo");
		pst.setDouble(3, 4000.00);
		pst.executeUpdate();
		//fouth record
		pst.setInt(1, 104);
		pst.setString(2, "airport");
		pst.setDouble(3, 3600.00);
		pst.executeUpdate();
		//5th record
		pst.setInt(1, 105);
		pst.setString(2, "watch");
		pst.setDouble(3, 300.00);
		pst.executeUpdate();
		//6th record
		pst.setInt(1, 106);
		pst.setString(2, "head phone");
		pst.setDouble(3, 3200.00);
		pst.executeUpdate();
	} catch (Exception e) {
		System.out.println("exception caught" +e.getMessage());
	}
	System.out.println("records added");
}
public static void showAllRecord() {
	try {
		pst = cn.prepareStatement(selectCommand);
		rs = pst.executeQuery(selectCommand);
		while (rs.next()) {
			int prodCode = rs.getInt("prodcode");
			String prodname = rs.getString("prodname");
			double price = rs.getDouble("price");
			System.out.println(prodCode + " " + prodname + " " + price);
		} 
	} catch (Exception e) {
		System.out.println("exception occure: " +e.getMessage());
	}
}
public static void deleteRecord() {
	try {
		pst = cn.prepareStatement(deleteCommand);
		pst.setInt(1, 101);
		pst.executeUpdate();
		System.out.println("product deleted sucessfully");
	} catch (Exception e) {
		System.out.println("exception caught" +e.getMessage());
	}
}
public static void updateRecord() {
	try {
		pst = cn.prepareStatement(updateCommand);
		pst.setString(1, "S25 new");
		pst.setDouble(2, 4000.00);
		pst.setInt(3, 101);
		pst.executeUpdate();
		System.out.println("record updated");
	} catch (Exception e) {
		System.out.println("exception caught" +e.getMessage());
	}
}
}
