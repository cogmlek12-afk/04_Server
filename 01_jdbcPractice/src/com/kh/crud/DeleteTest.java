package com.kh.crud;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class DeleteTest {
	/*
	 *  데이터삭제
	 */

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("삭제");
		int id = sc.nextInt();
	
	
	String sql = "DELETE FROM MEMBER WHERE ID = ?";
	
	try (Connection conn = DriverManager.getConnection(DBInfo.URL, DBInfo.USER, DBInfo.PASSWORD);) {
	
		PreparedStatement pstmt = conn.prepareStatement(sql);
		pstmt.setInt(1, id);
		int result = pstmt.executeUpdate();
		
		System.out.println(result + "행 삭제됨");
		
	} catch(SQLException e) {
		e.printStackTrace();
	}
	
	

	}}
