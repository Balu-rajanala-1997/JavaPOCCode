package day11;

public class Student {
	
	int stid;
	String stname;
	char stgrad;
	
	void printStudentData()
	{
		System.out.println(stid+ "" + stname + "" +stgrad);
		
	}
	
	
	void setStuData(int id,String name,char g)
	{
		stid=id;
		stname=name;
		stgrad=g;
	}
	
	
	Student(int id,String name,char g)
	{
		stid=id;
		stname=name;
		stgrad=g;
	}
	
	
	
	
	
	
}
