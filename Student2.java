import java.util.*;
class Student2{
		int id;
		String name;
		int marks;
	Student2(int id,String name,int marks){
		this.id=id;
		this.name=name;
		this.marks=marks;			
	}
	@Override
	public String toString(){
		return id+" "+name+" "+marks;
		
	}	
	class MarksComparator implements Comparator<Student2>{
	@Override
	public int compare(Student2 s1,Student2 s2){
	
		return s1.marks-s2.marks;
	}
	public static void main(String []args){
		List<Student2>student=new ArrayList<>();
		Student2 s1=new Student2(1,"Abhishek",140);
		student.add(s1);
		student.add(new Student2(2,"Sah",28));
		student.add(new Student2(3,"Zaid",88));
		student.add(new Student2(4,"Ankit",128));
		Collections.sort(student,(s1,s2)->(s1.marks-s2.marks));
		System.out.println(student);
	}
}
}	