package classNov042025;

public class InterfaceDriver02 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}

//Parent interface
interface Test1
{
}

//Child interface
interface Test2 extends Test1 
{
}

class Hello12
{
}

class Hello1234 extends Hello12 implements Test1, Test2		//one class can extends and implement more then one class and interface.
{
}