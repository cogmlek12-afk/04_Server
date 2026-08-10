package com.kh.basic;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionTest {

	public static void main(String[] args) {
		
		//오라클 사용자 계정 추가 : id : C##JDBC / pwd : JDBC 
		
		//오라클 접속 정보
		// 1) url : 로컬 pc
		 String url = "jdbc:oracle:thin:@localhost:1521:xe";
		 String userName = "C##JDBC";
		 String password = "JDBC";
		 
		/*
		 try {
		 //Class.forName("oracle.jdbc.driver.OracleDriver");
		 } catch (ClassNotFoundException e) {
			 e.printStackTrace();
		 }
		 */
		 
		 try (Connection conn = DriverManager.getConnection(url, userName, password);) {
			  
			 System.out.println("오라클 DB연결 성공 : " + conn);
			 
		 } catch (SQLException e) {
			 System.out.println("DB연결 실패 접속정보 확인하세요");
			 e.printStackTrace();
		 }
		 
		 
		 
		 System.out.println("드라이버 로드완료");
		 
	}

}
