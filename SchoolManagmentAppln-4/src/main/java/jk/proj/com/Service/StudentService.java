package jk.proj.com.Service;

import java.util.List;

import jk.proj.com.model.Student;

//write all the possible operation which can perform 
public interface StudentService {
	public void addStudentInfo(Student stu);
	public void deleteStudentInfo(int stuId); 
	public void updateStudentInfo(Student stu);
	public List<Student> searchAllStudent();
	public Student searchStudentById(int id);
	public List<Student> searchStudentByName(Student stu);
	public Student searchStudentByEmail(Student stu);
	/*
	 * //concrete Method default int getAllStudentCount() {
	 * System.out.println("start getAllStudentCount() "); return 0; }
	 */

}


