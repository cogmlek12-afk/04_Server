package com.kh.mvc.model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.kh.mvc.util.DBUtil;

public class MemberDAO {

	
	
	public List<MemberDTO> findAll() {
		
		List<MemberDTO> list = new ArrayList<>();
		
		String sql = "SELECT * FROM MEMBER ORDER BY ID DESC";
		
		
		try (Connection conn = DBUtil.getConnection()) {
			
			PreparedStatement pstmt = conn.prepareStatement(sql);
			
			ResultSet rset = pstmt.executeQuery();
			
			while(rset.next()) {
				
				MemberDTO m = new MemberDTO (
						rset.getInt("id"), 
						rset.getString("name"),
						rset.getString("email"),
						rset.getInt("age")
						);
						
				list.add(m);
			}
		} catch (SQLException e ) {
			
			e.printStackTrace();
			
		}
		return list;
	}
	
	
	//회원 등록 메소드 (데이터 추가)
	
	public void insert(MemberDTO m) {
		
	 String sql = "INSERT INTO MEMBER VALUES (SEQ_MEMBER_ID.NEXTVAL, ?, ?, ?)";
	 
	 
	  try ( Connection conn = DBUtil.getConnection();
	  PreparedStatement pstmt = conn.prepareStatement(sql);) {
		  
		  pstmt.setString(1, m.getName());
		  pstmt.setString(2, m.getEmail());
		  pstmt.setInt(3, m.getAge());
		  
		  int result = pstmt.executeUpdate();
		  
		  if(result > 0) {
			   System.out.println(result + "행추가됨");
	      } else {
	    	   System.out.println("추가된 행 없음");
	      }
		  
		  
	  } catch (SQLException e) {
		   e.printStackTrace();
	  }
	}
	
	
	
	
	
	
	
}
