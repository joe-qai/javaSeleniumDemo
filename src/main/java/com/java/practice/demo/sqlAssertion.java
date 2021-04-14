package com.java.practice.demo;

import java.sql.*;
import java.util.*;

/**
 * 
 * TODO:数据库断言
 *
 * @author Joe-Tester
 * @time 2021年3月28日
 * @file sqlAssertion.java
 */
public class sqlAssertion {
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub

		Connection Mycon = null;
		Statement Mystmt = null;
		ResultSet Myrset = null;

		// 测试一个字符串
		String s = "503808";
		
		String driver = "com.mysql.cj.jdbc.Driver";
		Class.forName(driver);
		String url = "jdbc:mysql://192.168.2.68:3306/";
		String dbName = "flaget_user_data";
		String user = "flaget_user";
		String pass = "NbQNJwPjpOwQKDppsj5yneWR";
		String SSL = "?zeroDateTimeBehavior=convertToNull&useSSL=false&allowPublicKeyRetrieval=true";
		
		// String query =
		// "SELECT id  from flaget_user_data.user WHERE partner_id=\'QGZ\' AND user_id=\'687e2f3f-1a75-4d65-bcf2-17be0f489a7f\'";
		String query = "SELECT id  from flaget_user_data.user WHERE id=2";
		Mycon = DriverManager.getConnection(url + dbName + SSL, user, pass);

		Mystmt = Mycon.createStatement();
		Myrset = Mystmt.executeQuery(query);

		// new一个hash字符集
		Set messageNum = new HashSet();

		while (Myrset.next()) {
			String MessageId = Myrset.getString(1);
			messageNum.add(MessageId);
			System.out.println("结果：" + MessageId);
		}
		// 输出字符集
		System.out.println("zzz:" + messageNum);

		Myrset.close();
		Mystmt.close();

		// 返回结果一个变量
		String result;

		// 断言，判断结果
		if (messageNum.contains(s)) {

			result = "PASS";

		} else {

			result = "FAILED";

		}
		System.out.println("判断：" + result);
	}

}