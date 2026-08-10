package com.kh.basic;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;


/*
 * JDBC용 객체
 * -Connection : DB 연결정보를 담고있는 객체
 * -Statement  : 연결된 DB에 완성된 SQL문을 전달해서 실행한 뒤에 결과를 받는 객체
 * -ResultSet  : SELECT 문 실행 후 조회 결과를 담는 커서 기반의 객체
*/

public class StatementTest {

	public static void main(String[] args) {
		String url = "jdbc:oracle:thin:@localhost:1521:xe";
		String user = "C##JDBC";
		String password = "JDBC";
		//실행할 쿼리문
		String searchName = "채희";
		String sql = "SELECT * FROM MEMBER WHERE NAME = '" + searchName + "'";
		
		//DB와 연결하깅
		try(Connection conn = DriverManager.getConnection (url, user, password)) {
			System.out.println("성공");
			
			Statement stmt = conn.createStatement();
			ResultSet rset = stmt.executeQuery(sql);
			
			if (rset.next()) {
				System.out.println("조회결과있음");
				
			 
				System.out.println(rset.getInt("id") + ","
						                 +rset.getString("name") + ","
						                 +rset.getString("email"));
			} else {
				System.out.println("조회결과없음");
			}
			
		} catch (SQLException e ) {
			System.out.println("오류발생");
			e.printStackTrace();
		}

	}

}
