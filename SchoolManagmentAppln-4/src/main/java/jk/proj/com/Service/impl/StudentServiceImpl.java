package jk.proj.com.Service.impl;

import java.util.List;

import jk.proj.com.Service.StudentService;
import jk.proj.com.dao.StudentDao;
import jk.proj.com.dao.impl.StudentDaoImpl;
import jk.proj.com.model.Student;

public class StudentServiceImpl implements StudentService {
	
	StudentDao studentDao=new StudentDaoImpl();//DD

	public void addStudentInfo(Student stu) {
		System.out.println("****3***StudentServiceImpl-addStudentInfo()**********");
		studentDao.addStudentInfo(stu);
		
	}

	public void deleteStudentInfo(int stuId) {
		studentDao.deleteStudentInfo(stuId);
		
	}

	public void updateStudentInfo(Student stu) {
		studentDao.searchAllStudent();
		
	}

	public List<Student> searchAllStudent() {
		System.out.println("****Start*****StudentServiceImpl-searchAllStudent()***********");
		return studentDao.searchAllStudent();
	}

	public Student searchStudentById(int sid) {
		System.out.println("***********StudentServiceImpl-searchStudentById()**********"+sid);
		Student stu=studentDao.searchStudentById(sid);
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
	
	
}
