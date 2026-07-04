package jk.proj.com.dao.impl;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import jk.proj.com.Service.StudentIdNotFoundException;
import jk.proj.com.Service.StudentService;
import jk.proj.com.dao.StudentDao;
import jk.proj.com.model.Address;
import jk.proj.com.model.Student;
import jk.proj.com.util.JDBCUtil;

public class StudentDaoImpl implements StudentDao {

	public String STUDENT_ADD_QUERY = "insert into studentinfo_tbl values(?,?,?,?,?,?,?)";
	public String ADDRESS_ADD_QUERY = "insert into addressinfo_tbl values(?,?,?,?,?,?,?,?)";
	public String STUDENT_DELETE_QUERY = "delete from studentinfo_tbl where stu_id=?";
	public String STUDENT_SEARCH_QUERY = "select * from StudentInfo_tbl";
	public String ADDRESS_SEARCH_QUERY = "select * from addressinfo_tbl where student_id=?";
	public String STUDENT_UPDATE_QUERY = "update StudentInfo_tbl set email=? where stu_id=?";
	public String STUDENT_SEARCH_QUERY_BYSID = "select * from StudentInfo_tbl where stu_id=?";
	
	public String STUDENT_SEARCH_QUERY_BYEMAILID = "select * from StudentInfo_tbl where email=?";

	private Connection con = null;
	private PreparedStatement ps1 = null;
	private PreparedStatement ps2 = null;
	private PreparedStatement ps3 = null;
	private PreparedStatement ps4 = null;


	public void addStudentInfo(Student stu) {
		System.out.println(">>>>>4>START>>StudentDaoImpl-addStudentInfo()>>>>>>>");
		try {
			con = JDBCUtil.getMysqlConnection();
			ps1 = con.prepareStatement(STUDENT_ADD_QUERY);//
			
			ps1.setInt(1, stu.getStudentId());
			ps1.setString(2, stu.getName());
			ps1.setInt(3, stu.getAge());
			ps1.setString(4, stu.getEmail());
			ps1.setLong(5, stu.getPhoneNo());
			ps1.setDate(6, new Date(stu.getDOB().getTime()));//long java.util.Date.getTime()
			ps1.setDate(7, new Date(stu.getCrdate().getTime()));//

			int stu_flag = ps1.executeUpdate();//insert , update ,  delete 
			
			System.out.println(" Student records inserted successfully " + stu_flag);

			for (Address add : stu.getAddList()) {

				ps1 = con.prepareStatement(ADDRESS_ADD_QUERY);
				
				ps1.setInt(1, add.getAddId());
				ps1.setInt(2, stu.getStudentId());//FK
				ps1.setString(3, add.getLane());
				ps1.setInt(4, add.getPincode());
				ps1.setInt(5, add.getHouseNo());
				ps1.setString(6, add.getDistrict());
				ps1.setString(7, add.getStates());
				ps1.setDate(8, new Date(stu.getCrdate().getTime()));

				int add_flag = ps1.executeUpdate();

				System.out.println(" Address records inserted successfully " + add_flag);
			}

		} catch (Exception e) {
			e.printStackTrace();
		} finally {

			JDBCUtil.cleanUp(con, ps1);

		}
		System.out.println(">>>>>4>ENDS>>StudentDaoImpl-addStudentInfo()>>>>>>>");

	}

	public void deleteStudentInfo(int stuId) {
		System.out.println("*******Call deleteStudentInfo()  ************");
		con = JDBCUtil.getMysqlConnection();
		try {
			ps2 = con.prepareStatement(STUDENT_DELETE_QUERY);
			ps2.setInt(1, stuId);
			int y = ps2.executeUpdate();//1
			if (y > 0) {
				System.out.println("Records has been  sucessfully deleted ");
			} else {
				System.out.println("Student id :" + stuId + " NOT FOUND so delete operation not completed.");
				try {
					throw new StudentIdNotFoundException();
				} catch (StudentIdNotFoundException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public void updateStudentInfo(Student stu) {
		// TODO Auto-generated method stub

	}

	public Student searchStudentById(int sid) {
		con = JDBCUtil.getMysqlConnection();
		Student stu=null;
		Address addres=null;
		
		List<Address>  addList=new ArrayList();
		
		try {
			ps1=con.prepareStatement(STUDENT_SEARCH_QUERY_BYSID);
			ps1.setInt(1, sid);
			
			ResultSet rs=ps1.executeQuery();
			
			while(rs.next()) {
				stu=new Student();
				addres=new Address();
				
				stu.setStudentId(rs.getInt(1));
				stu.setName(rs.getString(2));
				stu.setAge(rs.getInt(3));
				stu.setEmail(rs.getString(4));
				stu.setPhoneNo(rs.getLong(5));
				stu.setDOB(rs.getDate(6));
				stu.setCrdate(rs.getDate(7));
				
				
				System.out.println(stu.getStudentId());
				
				ps4 = con.prepareStatement(ADDRESS_SEARCH_QUERY);
				ps4.setInt(1, stu.getStudentId());
				ResultSet rs2 = ps4.executeQuery();
				while (rs2.next()) {
					addres = new Address();// 3 object will be created
					addres.setAddId(rs2.getInt(1));
					addres.setLane(rs2.getString(3));
					addres.setPincode(rs2.getInt(4));
					addres.setHouseNo(rs2.getInt(5));
					addres.setDistrict(rs2.getString(6));
					addres.setStates(rs2.getString(7));
					addres.setCrdate(rs2.getDate(8));
					
					addList.add(addres);// 3 object will added in the list

				}
				
				stu.setAddList(addList);
			
				
			}
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return stu;
		

	}

	public List<Student> searchStudentByName(Student stu) {
		return null;
		// TODO Auto-generated method stub

	}

	public Student searchStudentByEmail(Student stu) {
		return null;
		// TODO Auto-generated method stub

	}

	public List<Student> searchAllStudent() {
		System.out.println("****Start***StudentDaoImpl-searchAllStudent()************");
		List<Student> stuList = new ArrayList<Student>();
		List<Address> addList = null;
		Student stu = null;
		Address addres = null;
		con = JDBCUtil.getMysqlConnection();
		try {
			ps3 = con.prepareStatement(STUDENT_SEARCH_QUERY);
			ResultSet rs1 = ps3.executeQuery();//
			while (rs1.next()) {
				stu = new Student();
				stu.setStudentId(rs1.getInt(1));
				stu.setName(rs1.getString(2));
				stu.setAge(rs1.getInt(3));
				stu.setEmail(rs1.getString(4));
				stu.setPhoneNo(rs1.getLong(5));
				stu.setDOB(rs1.getDate(6));
				stu.setCrdate(rs1.getDate(7));
				stuList.add(stu);
				addList = new ArrayList<Address>();
				System.out.println(stu.getStudentId());
				ps4 = con.prepareStatement(ADDRESS_SEARCH_QUERY);
				ps4.setInt(1, stu.getStudentId());
				ResultSet rs2 = ps4.executeQuery();
				while (rs2.next()) {
					addres = new Address();// 3 object will be created
					addres.setAddId(rs2.getInt(1));
					addres.setLane(rs2.getString(3));
					addres.setPincode(rs2.getInt(4));
					addres.setHouseNo(rs2.getInt(5));
					addres.setDistrict(rs2.getString(6));
					addres.setStates(rs2.getString(7));
					addres.setCrdate(rs2.getDate(8));
					addList.add(addres);// 3 object will added in the list

				}
				stu.setAddList(addList);
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		System.out.println("****End***StudentDaoImpl-searchAllStudent()************");
		return stuList;

	}
	

}
