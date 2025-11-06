package class28Oct2025;

public class CompositionDriver {

	//driver class
	public static void main(String[] args) {
		
		//composition: dependent object is created along with depending objects. 
		College c = new College(1234, "Qspider", "Bangalore", new Student(1, "Adi", 40.5));
		
		//calling student class with variable reference st.
		c.st.studentdetails();
		//calling college class and it will print college class details.
		c.collegedetails();

	}

}
//College c = new College(1234, "Qspider", "Bangalore", new Student(1, "Adi", 40.5));