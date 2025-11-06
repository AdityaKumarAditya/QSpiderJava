package class30Oct2025;

//driver class
public class AutherDriver {

	public static void main(String[] args) 
	{
		Author a = new Author("ABCD", "Berlin");
		a.authordetails();							// print values on the basis of what we have passed during the constructor call.
		
		
		Book b = new Book(123, "XZY");
		b.bookdetails();
		b.authordetails();  						// here printing different values as we are calling this method through book object reference b and there is super call and we are passing parameters. // using child object reference to call authordetails method (method of parent object)
	}

}


//generalized object
class Author
{
	String authorname;								// use static if author name is fixed and assign value here instead in constructor.. 
	String authoraddress;
	
	public Author(String authorname, String authoraddress)
	{
		this.authorname=authorname;
		this.authoraddress=authoraddress;
	}
	public void authordetails()
	{
		System.out.println("Author name: "+authorname+" "+ "Author Address: "+authoraddress);
	}
}

//specialized object
class Book extends Author						//accessing the properties of author class.
{
	int bookcode;
	String bookname;
	
	public Book(int bookcode, String bookname)
	{
		super("Aditya", "Berlin");				//calling constructor of generalized object... if no constructor in another class then no need to write the super()
		this.bookcode=bookcode;
		this.bookname=bookname;
	}
	
	public void bookdetails()
	{
		System.out.println("Book code: "+bookcode+" "+ "Book name: "+bookname);
	}
}