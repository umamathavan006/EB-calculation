import java.util.Scanner;
class EbBill 
{
	public static void main(String[] args) 
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter customer name");
		String name=sc.next();
		System.out.println("Customer name"+name);
		
		System.out.println("Enter customer ID");
		int id=sc.nextInt();
		System.out.println("Customer ID:"+id);
		
		System.out.println("Select Type:");
		System.out.println("1.Residencial");
		System.out.println("2.Commercial");
		
		System.out.println("Please enter your choice:");
		int choice=sc.nextInt();
		System.out.println("choice:"+choice);
		
		System.out.println("Enter unit consumed:");
		int units=sc.nextInt();
		System.out.println("unit consumed:"+units);
		
		double bill=0;
		if(choice==1)
		{
			if(units>=1 && units<=100 )
				bill=0;
			else if(units>=101 && units<=200)
				bill=(units-100)*2.35;
			else if (units>=201 && units<=400)
				bill=(units-100)*4.70;
			else if(units>=401 && units<=500)
				bill=(units-100)*6.35;
		}
		else if(choice==2)
		{
			if(units>=1 && units<=100)
				bill=0;
			else if(units>=101 && units<=400)
				bill=(units-100)*4.70;
			else if(units>=401 && units<=500)
				bill=(units-100)*6.30;
			else if(units>=501 && units<=600)
				bill=(units-100)*8.40;
			else if(units>=601 && units<=1000)
				bill=(units-100)*10.50;
			else if(units>1000)
				bill=(units-100)*11.55;
		}
		else{
			System.out.println("Invalid Choice");
		}
		double gst=bill*18/100;
		double total=bill+gst;
		System.out.println("Total Bill: Rs."+total);
			
			
				
		
		
			
		
	}
}
