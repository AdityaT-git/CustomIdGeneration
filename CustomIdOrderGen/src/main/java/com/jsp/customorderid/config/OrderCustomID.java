package com.jsp.customorderid.config;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.hibernate.engine.jdbc.connections.spi.JdbcConnectionAccess;
import org.hibernate.engine.spi.SharedSessionContractImplementor;
import org.hibernate.id.IdentifierGenerator;

public class OrderCustomID implements IdentifierGenerator{
 
	@Override
	public Object generate(SharedSessionContractImplementor session, Object object) {
		int suffix = 0;
		String prefix = "Order";
		JdbcConnectionAccess access = session.getJdbcConnectionAccess();
		try {
			Connection con = access.obtainConnection();
			Statement st = con.createStatement();
			
			
			String sql = "Select nextVal('order_id_seq')";
			ResultSet rs = st.executeQuery(sql);
			
			while(rs.next()) {
				suffix= rs.getInt(1);
				System.out.println(suffix);
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return prefix+suffix;
	}

}
