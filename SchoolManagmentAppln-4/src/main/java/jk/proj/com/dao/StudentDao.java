package jk.proj.com.dao;

import java.util.List;

import jk.proj.com.model.Student;

public interface StudentDao {
	
	public void addStudentInfo(Student stu);
	public void deleteStudentInfo(int stuId); 
	public void updateStudentInfo(Student stu);
	public List<Student> searchAllStudent();
	public Student searchStudentById(int id);
	public List<Student> searchStudentByName(Student stu);
	public Student searchStudentByEmail(Student stu);


}
