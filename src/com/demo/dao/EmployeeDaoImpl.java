package com.demo.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.demo.beans.Employee;

public class EmployeeDaoImpl implements EmployeeDao {
	static Connection con;
    static {
    	     con=DBUtil.getMyConnection();
           }

	@Override
	public List<Employee> findAllEmployees() {
		try {
			PreparedStatement pgetAllEmp;
			pgetAllEmp=con.prepareStatement("select * from employee");
			
			List<Employee> elist=new ArrayList<>();
			ResultSet rs=pgetAllEmp.executeQuery();
			while(rs.next()) {
				elist.add(new Employee(rs.getInt(1),rs.getString(2),rs.getInt(3),rs.getString(4)));
			}
			return elist;
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
		
	}

	@Override
	public void save(Employee e) {
		try {
			PreparedStatement inspr;
			inspr=con.prepareStatement("insert into employee values(?,?,?,?)");
			inspr.setInt(1,e.getId());
			inspr.setString(2,e.getName());
			inspr.setInt(3,e.getAge());
			inspr.setString(4,e.getDept());
			int num=inspr.executeUpdate();
			if (num>0) {
				con.commit();
			}
			
		} catch (SQLException e1) {
			try {
				con.rollback();
			} catch (SQLException e2) {
				// TODO Auto-generated catch block
				e2.printStackTrace();
			}
			//e.printStackTrace();
		}
		
	}

	@Override
	public Employee findById(int id) {
		try {
			PreparedStatement pgetById;
			pgetById=con.prepareStatement("select * from employee where id=?");
			pgetById.setInt(1, id);
			ResultSet rs=pgetById.executeQuery();
			if(rs.next()) {
				return new Employee(rs.getInt(1),rs.getString(2),rs.getInt(3),rs.getString(4));
			}
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}

	@Override
	public boolean updateEmployee(Employee e) {
		try {
			PreparedStatement pupById;
			pupById=con.prepareStatement("update employee set name=?,age=?,dept=? where pid=?");
			pupById.setString(1, e.getName());
			pupById.setInt(2,e.getAge());
			pupById.setString(3, e.getDept());
			pupById.setInt(4, e.getId());
			int num=pupById.executeUpdate();
			if(num>0) {
				con.commit();
				return true;
			}
		} catch (SQLException e2) {
			try {
				con.rollback();
			} catch (SQLException e1) {
				// TODO Auto-generated catch block
				e1.printStackTrace();
			}
			e2.printStackTrace();
		}
		
		return false;
		
	}

}
