package com.kh.crud;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ReadTest {
	
	/* 
	 *  Read (데이터 조회) -> 회원 정보 조회, 검색등과 같이 저장된 데이터를 조회하는 기능
	 *  --> SQL (DQL) SELECT 사용!~
	 */

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String sql = "SELECT * FROM MEMBER";
		
		try (Connection conn = DriverManager.getConnection(DBInfo.URL,
				                                           DBInfo.USER,
				                                           DBInfo.PASSWORD)) {
			PreparedStatement pstmt = conn.prepareStatement(sql);
			
			
			ResultSet rs = pstmt.executeQuery();
			
			
			
			while(rs.next()) {
				
				int id = rs.getInt("id");
				String name = rs.getString("name");
				String email = rs.getString("email");
				int age = rs.getInt("age");
				
				System.out.printf("%d | %s | %s | %d\n", id, name, email, age);
			}
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

}
