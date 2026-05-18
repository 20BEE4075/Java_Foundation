package Practice;
import java.util.*;

class Student{
	 private String StudID;
	 private String StudName;
	 private String Stream;
	 private int age;
	 private double marks;

	Student(String S_ID, String S_Name, String Stream, int age, double Marks){
		this.StudID= S_ID;
		this.StudName= S_Name;
		this.Stream = Stream;
		this.age = age;
		this.marks= Marks;
	}
	
	public String getStudID() {
		return this.StudID;
	}
	public String getStudName() {
		return this.StudName;
	}
	public String getStream() {
		return this.Stream;
	}
	public int getage() {
		return this.age;
	}
	public double getmarks() {
		return this.marks;
	}
	public void setStudID(String studID) {
		this.StudID = studID;
	}
	public void setStudName(String studName) {
		this.StudName = studName;
	}
	public void setStream(String stream) {
		this.Stream = stream;
	}
	public void setAge(int Age) {
		this.age = Age;
	}
	public void setMarks(double Marks) {
		this.marks = Marks;
	}
}

public class Solution {
	static double findSecondMaxMarksByStream(ArrayList<Student> arr, String stream) {
		double first =0;
		double second = 0;
		for(Student val: arr) {
			if(val.getStream().equals(stream)) {
				if(val.getmarks()>first) {
					second =first;
					first = val.getmarks();
				}else if(val.getmarks() > second && first > val.getmarks()) {
					second=val.getmarks();
				}
			}
		}
		return second;
	}
	
	static ArrayList<Student> reduceMarksForStudents(ArrayList<Student> arr, double mark){
		ArrayList<Student> updatedMarkList = new ArrayList<>();
		for (Student val:arr) {
			Student student = val;
			if(val.getmarks()<mark) {
				student.setMarks(student.getmarks() - (student.getage()*0.1));
				updatedMarkList.add(student);
			}
		}
		return updatedMarkList;
	}
	
	
		public static void main(String args[]) throws Exception {
			Scanner sc = new Scanner(System.in);
			int in = sc.nextInt();
			if(in>0) {
				ArrayList<Student> arr= new ArrayList<>();
				for (int i=0; i<in; i++) {
					sc.nextLine();
					String StudID =sc.nextLine();
					String StudName = sc.nextLine();
					String Stream = sc.nextLine();
					int age = sc.nextInt();
					double marks = sc.nextDouble();
					Student x = new Student(StudID,StudName,Stream,age,marks);
					arr.add(x);
				}
				sc.nextLine();
				String stream = sc.nextLine();
				double mark = sc.nextDouble();
				double second = findSecondMaxMarksByStream(arr, stream);
				if(second > 0) {
					System.out.println(second);
				}else {
					System.out.println("No Student met the constraint");
				}
				
				ArrayList<Student> arr1 = reduceMarksForStudents(arr, mark);
				if(arr1.size()<1) {
					System.out.println("Student met the criteria");
				}
				for (Student val:arr1) {
					System.out.println(val.getStudID());
					System.out.println(val.getStudName());
					System.out.println(val.getStream());
					System.out.println(val.getage());
					System.out.printf("%.1f",val.getmarks());
					System.out.println();
			}
		}
			else {
				System.out.println("Size can't be a non negative integer");
			}
			sc.close();
		}
}
