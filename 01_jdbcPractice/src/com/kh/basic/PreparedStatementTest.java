package com.kh.basic;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/*
 * PreparedStatement
 * - Statement 와 동일하게 sql을 실행시키는 객체지만, 사용 방식과 동작흐름이 다름
 * - 변수의 값을 sql문에 포함시키면, 구문이 아닌 순수한 문자열 데이터로만 처리됨
 *   => 전체 조회 안됨
 */
public class PreparedStatementTest {
	
	public static void main(String[] args) {
		// DB 접속 정보 : url, 사용자명, 비밀번호
		 String url = "jdbc:oracle:thin:@localhost:1521:xe";
		 String userName = "C##JDBC";
		 String password = "JDBC";
		 
		 
		 
		 
		 
		 String searchName = "채희";
			String sql = "SELECT * FROM MEMBER WHERE NAME = ?";
			
			
			System.out.println(sql);
			
			
			
			try (Connection conn = DriverManager.getConnection(url, userName, password)) {
				
				PreparedStatement pstmt = conn.prepareStatement(sql);
				
				pstmt.setString(1, searchName);
				
				ResultSet rset = pstmt.executeQuery();
				
				if (rset.next()) {
					System.out.println("없음");
					
					System.out.println(rset.getInt("id")+","+ 
					rset.getString("name") + "," + 
							rset.getString("email"));
;				}
				
			} catch (SQLException e) {
				System.out.println("오류발생");
				e.printStackTrace();
			}
		
	}

}
