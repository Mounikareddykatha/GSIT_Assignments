package Day8Collections;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

class Student99
{
	int rollNo;
	String Name;
	String Course;
	public Student99(int rollNo, String name, String course) {
		
		this.rollNo = rollNo;
		this.Name = name;
		this.Course = course;
	}
	@Override
	public int hashCode() {
		return Objects.hash(Course, Name, Integer.valueOf(rollNo));
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Student99 other = (Student99) obj;
		return Objects.equals(Course, other.Course) && Objects.equals(Name, other.Name) && rollNo == other.rollNo;
	}
	
}
public class Daily_Assignment_11_11_26 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student99 s1=new Student99(101,"Rahul","Java");
		Student99 s2=new Student99(102,"Priya","Python");
		Student99 s3=new Student99(101,"Rahul","Java");
		Student99 s4=new Student99(103,"Amit","Java");
		Student99 s5=new Student99(102,"Priya","Java");
		Student99 s6=new Student99(101,"Rahul","selenium");
		
//		System.out.println(s1.hashCode());
//		System.out.println(s2.hashCode());
//		System.out.println(s3.hashCode());
//		System.out.println(s4.hashCode());
//		System.out.println(s5.hashCode());
//		System.out.println(s6.hashCode());
//		if(s1.equals(s3))
//		{
////			System.out.println("both are equal");
//			
//		}
//		else
//			System.out.println("both are not equal");
		Set<Student99>setB=new HashSet<Student99>();
		setB.add(s1);
		setB.add(s2);
		setB.add(s3);
		setB.add(s4);
		setB.add(s5);
		setB.add(s6);
		for(Student99 s:setB)
		{
			
			System.out.println("Student{rollNo="+s.rollNo+",name='"+s.Name+"',course='"+s.Course+"'}");
		}
		System.out.println("Total Students:"+setB.size());
		
		
	}

}
