package OOPS;

public class ObjectsAndClasses {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		new student(); //custom constructor is being called
		student s1= new student(); //Custom constructor is being called 
		s1.name="Anshul";
		s1.division='A';
		s1.rollNo=47;
		System.out.println(s1.name + " "+s1.division+" "+s1.rollNo);
		
	}
	
	static class student{
		int rollNo;
		String name;
		char division;
		
		//Constructor
		student(){
			System.out.println("The Constructor is Called");
		}
		
		//Parameterized Constructor
		student(int rollNo,String name,char division){
			this.rollNo=rollNo;
			this.name=name;
			this.division=division;
		}
	}

}
