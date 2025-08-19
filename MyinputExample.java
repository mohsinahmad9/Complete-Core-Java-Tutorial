import java.util.Scanner;
class MyinputExample
{
	public static void main(String[] args)
	{
		int marks, per;
		Scanner scan = new Scanner(System.in);
		System.out.print("Enter marks  : ");
		marks = scan.nextInt();
		per = marks/5;
		System.out.println("Marks Obtained  : "+marks);
		System.out.println("Percentage  : "+per);
		if(per>=75)
		{
			System.out.println("Division : Distinction");
		}
		else if(per>=60)
		{
			System.out.println("Division : First");
		}
		else if(per>=45)
		{
			System.out.println("Division : Second");
		}
		else if(per>=33)
		{
			System.out.println("Division : Third");
		}
		else
		{
			System.out.println("Result : Failed");
		}
	}
}