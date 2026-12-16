class student
{
int rollno;
String name;
void display()
{
System.out.println("Roll number="+rollno);
System.out.println("Name="+name);
}
	public static void main(String[]args)

	{
		student s1=new student();
		s1.rollno=101;
		s1.name="Shaun";
		s1.display();
		
		

	}
}