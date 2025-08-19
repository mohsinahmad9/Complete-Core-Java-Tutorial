import java.util.Scanner;
class AirTicket
{
	public static void main(String [] args)
	{
		int op,age=0,fare=0, dis=0;
		Scanner scan = new Scanner(System.in);
		System.out.println("1.Indigo 2.GoAir");
		System.out.println("Choose Air lines 1 or 2");
		op = scan.nextInt();
		
		if(op==1 || op==2)
		{
			System.out.println("Enter Passanger Age : ");
			age = scan.nextInt();
		
			System.out.println("Enter Flight Fare : ");
			fare = scan.nextInt();
		}
		if(op==1)//indigo 50 10 20
		{
			if(age<=10)
			{
				//children
				dis = 50;
			}
			else{
					if(age>=60)
					{
						//senior citizon
						dis = 20;
					}
					else{
						//adults
						dis = 10;
					}
			}
		}
		else if(op==2)//GoAir 40 20 30
		{
			if(age<=10)
			{
				//children
				dis = 40;
			}
			else{
					if(age>=60)
					{
						//senior citizon
						dis = 20;
					}
					else{
						//adults
						dis = 30;
					}
			}
		}
		else
		{
				System.out.println("Invalid Input");
		}
		if(op==1 || op==2)
		{
			System.out.println("\nFare : Rs."+fare);
			System.out.println("Discount % : "+dis);
			fare = fare - fare * dis/100;
			System.out.println("After Discount : Rs."+fare);
		}
	}
}