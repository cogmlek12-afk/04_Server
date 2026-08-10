package com.kh.crud;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class UpdateTest {
	
	public static void main(String[] args) {
	
		Scanner sc = new Scanner(System.in);
		
		System.out.print("변경할 아이디 입력 : ");
		int id = sc.nextInt();
		
		System.out.print("새 이메일 입력 : ");
		String email = sc.next();
		
		
		
		String sql = "UPDATE MEMBER SET EMAIL = ? WHERE ID = ?";
		
		try (Connection conn = DriverManager.getConnection
				(DBInfo.URL, DBInfo.USER, DBInfo.PASSWORD);) {
			
			PreparedStatement pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, email);
            pstmt.setInt(2, id);

            int result = pstmt.executeUpdate();
			System.out.println(result + "행의 이메일이" + email + "로 변경됨");
		
	} catch (SQLException e) {
		e.printStackTrace();
	}

	}
}
