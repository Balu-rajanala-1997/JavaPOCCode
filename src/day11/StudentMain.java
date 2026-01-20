package day11;

public class StudentMain {

	public static void main(String[] args) {
		
		//Student stu=new Student();
		 
		//1). assign data using object reference
		/*
		 * stu.stid=200; stu.stname="Gopal"; stu.stgrad='A';
		 */

		//2). assigning data by using user defined method
		//stu.setStuData(300, "Raja", 'A');
		
		//3). using constructor
		Student stu=new Student(400, "Balu", 'B');
		
		
		
		stu.printStudentData();
		
	}

}
