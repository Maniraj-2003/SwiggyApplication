import java.util.*;
class swiggy 
{
	static Scanner sc=new Scanner (System.in);
	public static void main(String[] args)throws Exception 
	{
		System.out.println("\t\t\tWelcome to Swiggy");
		System.out.println("select the Hotel");
		System.out.println("*************************");
		System.out.println("1.Buhari\n2.KFC\n3.Amma Canteen\n4.A2B");
		int hotel=sc.nextInt();
		System.out.println("processing.............");
		Thread.sleep(2000);
		switch (hotel)
		{
		case 1:{
			System.out.println("\t\t\tGrettings from Buhari");
		    System.out.println("select your Favorite food....");
			System.out.println("------------------------------");
			System.out.println("1.Mutton Briyani\n2.chicken Briyani\n3.chicken 65");
			int bufood=sc.nextInt();
			
			switch (bufood)
			{
			case 1:{
				System.out.println("Mutton Birayani------>Rs.380");
				double cb=380;
				System.out.print("Enter the Quantity:");
				int cbquantity=sc.nextInt();
				double cbtotal=cb*cbquantity;
				System.out.println("processing.............");
		Thread.sleep(2000);
				System.out.println("\t\t\tTotal bill:"+cbtotal);
				System.out.println("1.continue\n2.break");
				int con=sc.nextInt();
				if(con==1)
				{
					System.out.println(" Payment processing.............");
		Thread.sleep(2000);
					System.out.println("\t\t\tSelect payment Mode");
					System.out.println("1.G.Pay\n2.Phone.Pay");
					int payment=sc.nextInt();
					switch (payment)
					{
					case 1:{
						System.out.println("Bill amount"+cbtotal);
						System.out.print("Enter the Bill Amount:");
						int user_bill=sc.nextInt();
						if (cbtotal==user_bill)
						{
							System.out.print("\t\t\tGenereting OTP:");
							int system_otp=(int)(Math.random()*999+999);
							Thread.sleep(3000);
							System.out.println(system_otp);
							System.out.print("\t\t\tEnter the otp:");
							int user_otp=sc.nextInt();
							if (system_otp==user_otp)
							{
								System.out.println("\t\t\tOrder Placed\nOrder will be delivered in 30 minutes");
							}
							else
							{
								System.out.println("Order not placed");
							}
						}
						else 
						{
							System.out.println("Amount in not Matching");
						}
						break;}//gpay
					case 2:{
						System.out.println(" Payment processing.............");
		Thread.sleep(2000);
						System.out.println("Bill amount"+cbtotal);
						System.out.print("Enter the Bill Amount:");
						int user_bill=sc.nextInt();
						if (cbtotal==user_bill)
						{
							System.out.print("\t\t\tGenereting OTP:");
							int system_otp=(int)(Math.random()*999+999);
							Thread.sleep(3000);
							System.out.println(system_otp);
							System.out.print("\t\t\tEnter the otp:");
							int user_otp=sc.nextInt();
							if (system_otp==user_otp)
							{System.out.println("processing.............");
		Thread.sleep(2000);
								System.out.println("\t\t\tOrder Placed\nOrder will be delivered in 30 minutes");
							}
							else
							{
								System.out.println("Order not placed");
							}
						}
						else 
						{
							System.out.println("Amount in not Matching");
						}
						break;}//phone pay
					default:{
						System.out.println("Wrong payament selection");
						break;}
					
					}
				}
				else
				{
					break;
				}
				break;}//mutton birayani
			case 2:{
				System.out.println("chicken Birayani------>Rs.280");
				double cb=280;
				System.out.print("Enter the Quantity:");
				int cbquantity=sc.nextInt();
				double cbtotal=cb*cbquantity;
				System.out.println("processing.............");
		Thread.sleep(2000);
				System.out.println("\t\t\tTotal bill:"+cbtotal);
				System.out.println("1.continue\n2.break");
				int con=sc.nextInt();
				if(con==1)
				{
					System.out.println(" Payment processing.............");
		Thread.sleep(2000);
					System.out.println("\t\t\tSelect payment Mode");
					System.out.println("1.G.Pay\n2.Phone.Pay");
					int payment=sc.nextInt();
					switch (payment)
					{
					case 1:{
						System.out.println("Bill amount"+cbtotal);
						System.out.print("Enter the Bill Amount:");
						int user_bill=sc.nextInt();
						if (cbtotal==user_bill)
						{
							System.out.print("\t\t\tGenereting OTP:");
							int system_otp=(int)(Math.random()*999+999);
							Thread.sleep(3000);
							System.out.println(system_otp);
							System.out.print("\t\t\tEnter the otp:");
							int user_otp=sc.nextInt();
							if (system_otp==user_otp)
							{
								System.out.println("processing.............");
		Thread.sleep(2000);
								System.out.println("\t\t\tOrder Placed\nOrder will be delivered in 30 minutes");
							}
							else
							{
								System.out.println("Order not placed");
							}
						}
						else 
						{
							System.out.println("Amount in not Matching");
						}
						break;}//gpay
					case 2:{
						System.out.println(" payment processing.............");
		Thread.sleep(2000);
						System.out.println("Bill amount"+cbtotal);
						System.out.print("Enter the Bill Amount:");
						int user_bill=sc.nextInt();
						if (cbtotal==user_bill)
						{
							System.out.print("\t\t\tGenereting OTP:");
							int system_otp=(int)(Math.random()*999+999);
							Thread.sleep(3000);
							System.out.println(system_otp);
							System.out.print("\t\t\tEnter the otp:");
							int user_otp=sc.nextInt();
							if (system_otp==user_otp)
							{
								System.out.println("processing.............");
		Thread.sleep(2000);
								System.out.println("\t\t\tOrder Placed\nOrder will be delivered in 30 minutes");
							}
							else
							{
								System.out.println("Order not placed");
							}
						}
						else 
						{
							System.out.println("Amount in not Matching");
						}
						break;}//phone pay
					default:{
						System.out.println("Wrong payament selection");
						break;}
					
					}
				}
				else
				{
					break;
				}
				break;}//chicken birayani
			case 3:{
				System.out.println("chicken 65------>Rs.80");
				double cb=80;
				System.out.print("Enter the Quantity:");
				int cbquantity=sc.nextInt();
				double cbtotal=cb*cbquantity;
				System.out.println("processing.............");
		Thread.sleep(2000);
				System.out.println("\t\t\tTotal bill:"+cbtotal);
				System.out.println("1.continue\n2.break");
				int con=sc.nextInt();
				if(con==1)
				{
					System.out.println("\t\t\tSelect payment Mode");
					System.out.println("1.G.Pay\n2.Phone.Pay");
					int payment=sc.nextInt();
					switch (payment)
					{
					case 1:{
						System.out.println(" payment processing.............");
		Thread.sleep(2000);
						System.out.println("Bill amount"+cbtotal);
						System.out.print("Enter the Bill Amount:");
						int user_bill=sc.nextInt();
						if (cbtotal==user_bill)
						{
							System.out.print("\t\t\tGenereting OTP:");
							int system_otp=(int)(Math.random()*999+999);
							Thread.sleep(3000);
							System.out.println(system_otp);
							System.out.print("\t\t\tEnter the otp:");
							int user_otp=sc.nextInt();
							if (system_otp==user_otp)
							{
								System.out.println("\t\t\tOrder Placed\nOrder will be delivered in 30 minutes");
							}
							else
							{
								System.out.println("Order not placed");
							}
						}
						else 
						{
							System.out.println("Amount in not Matching");
						}
						break;}//gpay
					case 2:{
						
						System.out.println("Bill amount"+cbtotal);
						System.out.print("Enter the Bill Amount:");
						int user_bill=sc.nextInt();
						if (cbtotal==user_bill)
						{
							System.out.print("\t\t\tGenereting OTP:");
							int system_otp=(int)(Math.random()*999+999);
							Thread.sleep(3000);
							System.out.println(system_otp);
							System.out.print("\t\t\tEnter the otp:");
							int user_otp=sc.nextInt();
							if (system_otp==user_otp)
							{
								System.out.println("\t\t\tOrder Placed\nOrder will be delivered in 30 minutes");
							}
							else
							{
								System.out.println("Order not placed");
							}
						}
						else 
						{
							System.out.println("Amount in not Matching");
						}
						break;}//phone pay
					default:{
						System.out.println("Wrong payament selection");
						break;}
					
					}
				}
				else
				{
					break;
				}
				break;}//chicken 65
			default:{
				System.out.println("No food found");
				break;}
			}
			break;}//1.buhari
		case 2:{
			System.out.println("\t\t\tGrettings from KFC");
		    System.out.println("select your Favorite food....");
			System.out.println("------------------------------");
			System.out.println("1.pizza\n2.chicken Burger\n3.French Fries");
			int food=sc.nextInt();
			switch (food)
			{
			case 1:{
				System.out.println("Pizza------>Rs.200");
				double cb=200;
				System.out.print("Enter the Quantity:");
				int cbquantity=sc.nextInt();
				double cbtotal=cb*cbquantity;
				System.out.println("\t\t\tTotal bill:"+cbtotal);
				System.out.println("1.continue\n2.break");
				int con=sc.nextInt();
				if(con==1)
				{
					System.out.println("\t\t\tSelect payment Mode");
					System.out.println("1.G.Pay\n2.Phone.Pay");
					int payment=sc.nextInt();
					switch (payment)
					{
					case 1:{
						System.out.println("Bill amount"+cbtotal);
						System.out.print("Enter the Bill Amount:");
						int user_bill=sc.nextInt();
						if (cbtotal==user_bill)
						{
							System.out.print("\t\t\tGenereting OTP:");
							int system_otp=(int)(Math.random()*999+999);
							Thread.sleep(3000);
							System.out.println(system_otp);
							System.out.print("\t\t\tEnter the otp:");
							int user_otp=sc.nextInt();
							if (system_otp==user_otp)
							{
								System.out.println("\t\t\tOrder Placed\nOrder will be delivered in 30 minutes");
							}
							else
							{
								System.out.println("Order not placed");
							}
						}
						else 
						{
							System.out.println("Amount in not Matching");
						}
						break;}//gpay
					case 2:{
						
						System.out.println("Bill amount"+cbtotal);
						System.out.print("Enter the Bill Amount:");
						int user_bill=sc.nextInt();
						if (cbtotal==user_bill)
						{
							System.out.print("\t\t\tGenereting OTP:");
							int system_otp=(int)(Math.random()*999+999);
							Thread.sleep(3000);
							System.out.println(system_otp);
							System.out.print("\t\t\tEnter the otp:");
							int user_otp=sc.nextInt();
							if (system_otp==user_otp)
							{
								System.out.println("\t\t\tOrder Placed\nOrder will be delivered in 30 minutes");
							}
							else
							{
								System.out.println("Order not placed");
							}
						}
						else 
						{
							System.out.println("Amount in not Matching");
						}
						break;}//phone pay
					default:{
						System.out.println("Wrong payament selection");
						break;}
					
					}
				}
				else
				{
					break;
				}
				break;}//pizza
			case 2:{
				System.out.println("chicken Burger------>Rs.150");
				double cb=150;
				System.out.print("Enter the Quantity:");
				int cbquantity=sc.nextInt();
				double cbtotal=cb*cbquantity;
				System.out.println("\t\t\tTotal bill:"+cbtotal);
				System.out.println("1.continue\n2.break");
				int con=sc.nextInt();
				if(con==1)
				{
					System.out.println("\t\t\tSelect payment Mode");
					System.out.println("1.G.Pay\n2.Phone.Pay");
					int payment=sc.nextInt();
					switch (payment)
					{
					case 1:{
						System.out.println("Bill amount"+cbtotal);
						System.out.print("Enter the Bill Amount:");
						int user_bill=sc.nextInt();
						if (cbtotal==user_bill)
						{
							System.out.print("\t\t\tGenereting OTP:");
							int system_otp=(int)(Math.random()*999+999);
							Thread.sleep(3000);
							System.out.println(system_otp);
							System.out.print("\t\t\tEnter the otp:");
							int user_otp=sc.nextInt();
							if (system_otp==user_otp)
							{
								System.out.println("\t\t\tOrder Placed\nOrder will be delivered in 30 minutes");
							}
							else
							{
								System.out.println("Order not placed");
							}
						}
						else 
						{
							System.out.println("Amount in not Matching");
						}
						break;}//gpay
					case 2:{
						
						System.out.println("Bill amount"+cbtotal);
						System.out.print("Enter the Bill Amount:");
						int user_bill=sc.nextInt();
						if (cbtotal==user_bill)
						{
							System.out.print("\t\t\tGenereting OTP:");
							int system_otp=(int)(Math.random()*999+999);
							Thread.sleep(3000);
							System.out.println(system_otp);
							System.out.print("\t\t\tEnter the otp:");
							int user_otp=sc.nextInt();
							if (system_otp==user_otp)
							{
								System.out.println("\t\t\tOrder Placed\nOrder will be delivered in 30 minutes");
							}
							else
							{
								System.out.println("Order not placed");
							}
						}
						else 
						{
							System.out.println("Amount in not Matching");
						}
						break;}//phone pay
					default:{
						System.out.println("Wrong payament selection");
						break;}
					
					}
				}
				else
				{
					break;
				}
				break;}//chicken burger
			case 3:{
				System.out.println("French Fries------>Rs.80");
				double cb=80;
				System.out.print("Enter the Quantity:");
				int cbquantity=sc.nextInt();
				double cbtotal=cb*cbquantity;
				System.out.println("\t\t\tTotal bill:"+cbtotal);
				System.out.println("1.continue\n2.break");
				int con=sc.nextInt();
				if(con==1)
				{
					System.out.println("\t\t\tSelect payment Mode");
					System.out.println("1.G.Pay\n2.Phone.Pay");
					int payment=sc.nextInt();
					switch (payment)
					{
					case 1:{
						System.out.println("Bill amount"+cbtotal);
						System.out.print("Enter the Bill Amount:");
						int user_bill=sc.nextInt();
						if (cbtotal==user_bill)
						{
							System.out.print("\t\t\tGenereting OTP:");
							int system_otp=(int)(Math.random()*999+999);
							Thread.sleep(3000);
							System.out.println(system_otp);
							System.out.print("\t\t\tEnter the otp:");
							int user_otp=sc.nextInt();
							if (system_otp==user_otp)
							{
								System.out.println("\t\t\tOrder Placed\nOrder will be delivered in 30 minutes");
							}
							else
							{
								System.out.println("Order not placed");
							}
						}
						else 
						{
							System.out.println("Amount in not Matching");
						}
						break;}//gpay
					case 2:{
						
						System.out.println("Bill amount"+cbtotal);
						System.out.print("Enter the Bill Amount:");
						int user_bill=sc.nextInt();
						if (cbtotal==user_bill)
						{
							System.out.print("\t\t\tGenereting OTP:");
							int system_otp=(int)(Math.random()*999+999);
							Thread.sleep(3000);
							System.out.println(system_otp);
							System.out.print("\t\t\tEnter the otp:");
							int user_otp=sc.nextInt();
							if (system_otp==user_otp)
							{
								System.out.println("\t\t\tOrder Placed\nOrder will be delivered in 30 minutes");
							}
							else
							{
								System.out.println("Order not placed");
							}
						}
						else 
						{
							System.out.println("Amount in not Matching");
						}
						break;}//phone pay
					default:{
						System.out.println("Wrong payament selection");
						break;}
					
					}
				}
				else
				{
					break;
				}
				break;}//french fries
			default:{
				System.out.println("No food found");
				break;}
			}
			break;}//2.Kfc
		case 3:{
			System.out.println("\t\t\tGrettings from Amma Canteen");
		    System.out.println("select your Favorite food....");
			System.out.println("------------------------------");
			System.out.println("1.Idli\n2.Pongal\n3.Poori");
			int bufood=sc.nextInt();
			switch (bufood)
			{
			case 1:{
				System.out.println("Idli------>Rs.3");
				double cb=3;
				System.out.print("Enter the Quantity:");
				int cbquantity=sc.nextInt();
				double cbtotal=cb*cbquantity;
				System.out.println("\t\t\tTotal bill:"+cbtotal);
				System.out.println("1.continue\n2.break");
				int con=sc.nextInt();
				if(con==1)
				{
					System.out.println("\t\t\tSelect payment Mode");
					System.out.println("1.G.Pay\n2.Phone.Pay");
					int payment=sc.nextInt();
					switch (payment)
					{
					case 1:{
						System.out.println("Bill amount"+cbtotal);
						System.out.print("Enter the Bill Amount:");
						int user_bill=sc.nextInt();
						if (cbtotal==user_bill)
						{
							System.out.print("\t\t\tGenereting OTP:");
							int system_otp=(int)(Math.random()*999+999);
							Thread.sleep(3000);
							System.out.println(system_otp);
							System.out.print("\t\t\tEnter the otp:");
							int user_otp=sc.nextInt();
							if (system_otp==user_otp)
							{
								System.out.println("\t\t\tOrder Placed\nOrder will be delivered in 30 minutes");
							}
							else
							{
								System.out.println("Order not placed");
							}
						}
						else 
						{
							System.out.println("Amount in not Matching");
						}
						break;}//gpay
					case 2:{
						
						System.out.println("Bill amount"+cbtotal);
						System.out.print("Enter the Bill Amount:");
						int user_bill=sc.nextInt();
						if (cbtotal==user_bill)
						{
							System.out.print("\t\t\tGenereting OTP:");
							int system_otp=(int)(Math.random()*999+999);
							Thread.sleep(3000);
							System.out.println(system_otp);
							System.out.print("\t\t\tEnter the otp:");
							int user_otp=sc.nextInt();
							if (system_otp==user_otp)
							{
								System.out.println("\t\t\tOrder Placed\nOrder will be delivered in 30 minutes");
							}
							else
							{
								System.out.println("Order not placed");
							}
						}
						else 
						{
							System.out.println("Amount in not Matching");
						}
						break;}//phone pay
					default:{
						System.out.println("Wrong payament selection");
						break;}
					
					}
				}
				else
				{
					break;
				}
				break;}//Idli
			case 2:{
				System.out.println("Pongal------>Rs.5");
				double cb=5;
				System.out.print("Enter the Quantity:");
				int cbquantity=sc.nextInt();
				double cbtotal=cb*cbquantity;
				System.out.println("\t\t\tTotal bill:"+cbtotal);
				System.out.println("1.continue\n2.break");
				int con=sc.nextInt();
				if(con==1)
				{
					System.out.println("\t\t\tSelect payment Mode");
					System.out.println("1.G.Pay\n2.Phone.Pay");
					int payment=sc.nextInt();
					switch (payment)
					{
					case 1:{
						System.out.println("Bill amount"+cbtotal);
						System.out.print("Enter the Bill Amount:");
						int user_bill=sc.nextInt();
						if (cbtotal==user_bill)
						{
							System.out.print("\t\t\tGenereting OTP:");
							int system_otp=(int)(Math.random()*999+999);
							Thread.sleep(3000);
							System.out.println(system_otp);
							System.out.print("\t\t\tEnter the otp:");
							int user_otp=sc.nextInt();
							if (system_otp==user_otp)
							{
								System.out.println("\t\t\tOrder Placed\nOrder will be delivered in 30 minutes");
							}
							else
							{
								System.out.println("Order not placed");
							}
						}
						else 
						{
							System.out.println("Amount in not Matching");
						}
						break;}//gpay
					case 2:{
						
						System.out.println("Bill amount"+cbtotal);
						System.out.print("Enter the Bill Amount:");
						int user_bill=sc.nextInt();
						if (cbtotal==user_bill)
						{
							System.out.print("\t\t\tGenereting OTP:");
							int system_otp=(int)(Math.random()*999+999);
							Thread.sleep(3000);
							System.out.println(system_otp);
							System.out.print("\t\t\tEnter the otp:");
							int user_otp=sc.nextInt();
							if (system_otp==user_otp)
							{
								System.out.println("\t\t\tOrder Placed\nOrder will be delivered in 30 minutes");
							}
							else
							{
								System.out.println("Order not placed");
							}
						}
						else 
						{
							System.out.println("Amount in not Matching");
						}
						break;}//phone pay
					default:{
						System.out.println("Wrong payament selection");
						break;}
					
					}
				}
				else
				{
					break;
				}
				break;}//pongal
			case 3:{
				System.out.println("Poori------>Rs.4");
				double cb=4;
				System.out.print("Enter the Quantity:");
				int cbquantity=sc.nextInt();
				double cbtotal=cb*cbquantity;
				System.out.println("\t\t\tTotal bill:"+cbtotal);
				System.out.println("1.continue\n2.break");
				int con=sc.nextInt();
				if(con==1)
				{
					System.out.println("\t\t\tSelect payment Mode");
					System.out.println("1.G.Pay\n2.Phone.Pay");
					int payment=sc.nextInt();
					switch (payment)
					{
					case 1:{
						System.out.println("Bill amount"+cbtotal);
						System.out.print("Enter the Bill Amount:");
						int user_bill=sc.nextInt();
						if (cbtotal==user_bill)
						{
							System.out.print("\t\t\tGenereting OTP:");
							int system_otp=(int)(Math.random()*999+999);
							Thread.sleep(3000);
							System.out.println(system_otp);
							System.out.print("\t\t\tEnter the otp:");
							int user_otp=sc.nextInt();
							if (system_otp==user_otp)
							{
								System.out.println("\t\t\tOrder Placed\nOrder will be delivered in 30 minutes");
							}
							else
							{
								System.out.println("Order not placed");
							}
						}
						else 
						{
							System.out.println("Amount in not Matching");
						}
						break;}//gpay
					case 2:{
						
						System.out.println("Bill amount"+cbtotal);
						System.out.print("Enter the Bill Amount:");
						int user_bill=sc.nextInt();
						if (cbtotal==user_bill)
						{
							System.out.print("\t\t\tGenereting OTP:");
							int system_otp=(int)(Math.random()*999+999);
							Thread.sleep(3000);
							System.out.println(system_otp);
							System.out.print("\t\t\tEnter the otp:");
							int user_otp=sc.nextInt();
							if (system_otp==user_otp)
							{
								System.out.println("\t\t\tOrder Placed\nOrder will be delivered in 30 minutes");
							}
							else
							{
								System.out.println("Order not placed");
							}
						}
						else 
						{
							System.out.println("Amount in not Matching");
						}
						break;}//phone pay
					default:{
						System.out.println("Wrong payament selection");
						break;}
					
					}
				}
				else
				{
					break;
				}
				break;}//poori
			default:{
				System.out.println("No food found");
				break;}
			}
			break;}//3.amma canteen
		case 4:{
			System.out.println("\t\t\tGrettings from A2B");
		    System.out.println("select your Favorite food....");
			System.out.println("------------------------------");
			System.out.println("1.Chapatti\n2.Parotta\n3.Dhosa");
			int bufood=sc.nextInt();
			switch (bufood)
			{
			case 1:{
				System.out.println("Chapatti------>Rs.30");
				double cb=30;
				System.out.print("Enter the Quantity:");
				int cbquantity=sc.nextInt();
				double cbtotal=cb*cbquantity;
				System.out.println("\t\t\tTotal bill:"+cbtotal);
				System.out.println("1.continue\n2.break");
				int con=sc.nextInt();
				if(con==1)
				{
					System.out.println("\t\t\tSelect payment Mode");
					System.out.println("1.G.Pay\n2.Phone.Pay");
					int payment=sc.nextInt();
					switch (payment)
					{
					case 1:{
						System.out.println("Bill amount"+cbtotal);
						System.out.print("Enter the Bill Amount:");
						int user_bill=sc.nextInt();
						if (cbtotal==user_bill)
						{
							System.out.print("\t\t\tGenereting OTP:");
							int system_otp=(int)(Math.random()*999+999);
							Thread.sleep(3000);
							System.out.println(system_otp);
							System.out.print("\t\t\tEnter the otp:");
							int user_otp=sc.nextInt();
							if (system_otp==user_otp)
							{
								System.out.println("\t\t\tOrder Placed\nOrder will be delivered in 30 minutes");
							}
							else
							{
								System.out.println("Order not placed");
							}
						}
						else 
						{
							System.out.println("Amount in not Matching");
						}
						break;}//gpay
					case 2:{
						
						System.out.println("Bill amount"+cbtotal);
						System.out.print("Enter the Bill Amount:");
						int user_bill=sc.nextInt();
						if (cbtotal==user_bill)
						{
							System.out.print("\t\t\tGenereting OTP:");
							int system_otp=(int)(Math.random()*999+999);
							Thread.sleep(3000);
							System.out.println(system_otp);
							System.out.print("\t\t\tEnter the otp:");
							int user_otp=sc.nextInt();
							if (system_otp==user_otp)
							{
								System.out.println("\t\t\tOrder Placed\nOrder will be delivered in 30 minutes");
							}
							else
							{
								System.out.println("Order not placed");
							}
						}
						else 
						{
							System.out.println("Amount in not Matching");
						}
						break;}//phone pay
					default:{
						System.out.println("Wrong payament selection");
						break;}
					
					}
				}
				else
				{
					break;
				}
				break;}//chapatti
			case 2:{
				System.out.println("Parotta------>Rs.20");
				double cb=20;
				System.out.print("Enter the Quantity:");
				int cbquantity=sc.nextInt();
				double cbtotal=cb*cbquantity;
				System.out.println("\t\t\tTotal bill:"+cbtotal);
				System.out.println("1.continue\n2.break");
				int con=sc.nextInt();
				if(con==1)
				{
					System.out.println("\t\t\tSelect payment Mode");
					System.out.println("1.G.Pay\n2.Phone.Pay");
					int payment=sc.nextInt();
					switch (payment)
					{
					case 1:{
						System.out.println("Bill amount"+cbtotal);
						System.out.print("Enter the Bill Amount:");
						int user_bill=sc.nextInt();
						if (cbtotal==user_bill)
						{
							System.out.print("\t\t\tGenereting OTP:");
							int system_otp=(int)(Math.random()*999+999);
							Thread.sleep(3000);
							System.out.println(system_otp);
							System.out.print("\t\t\tEnter the otp:");
							int user_otp=sc.nextInt();
							if (system_otp==user_otp)
							{
								System.out.println("\t\t\tOrder Placed\nOrder will be delivered in 30 minutes");
							}
							else
							{
								System.out.println("Order not placed");
							}
						}
						else 
						{
							System.out.println("Amount in not Matching");
						}
						break;}//gpay
					case 2:{
						
						System.out.println("Bill amount"+cbtotal);
						System.out.print("Enter the Bill Amount:");
						int user_bill=sc.nextInt();
						if (cbtotal==user_bill)
						{
							System.out.print("\t\t\tGenereting OTP:");
							int system_otp=(int)(Math.random()*999+999);
							Thread.sleep(3000);
							System.out.println(system_otp);
							System.out.print("\t\t\tEnter the otp:");
							int user_otp=sc.nextInt();
							if (system_otp==user_otp)
							{
								System.out.println("\t\t\tOrder Placed\nOrder will be delivered in 30 minutes");
							}
							else
							{
								System.out.println("Order not placed");
							}
						}
						else 
						{
							System.out.println("Amount in not Matching");
						}
						break;}//phone pay
					default:{
						System.out.println("Wrong payament selection");
						break;}
					
					}
				}
				else
				{
					break;
				}
				break;}//parotta
			case 3:{
				System.out.println("Dhosa------>Rs.20");
				double cb=20;
				System.out.print("Enter the Quantity:");
				int cbquantity=sc.nextInt();
				double cbtotal=cb*cbquantity;
				System.out.println("\t\t\tTotal bill:"+cbtotal);
				System.out.println("1.continue\n2.break");
				int con=sc.nextInt();
				if(con==1)
				{
					System.out.println("\t\t\tSelect payment Mode");
					System.out.println("1.G.Pay\n2.Phone.Pay");
					int payment=sc.nextInt();
					switch (payment)
					{
					case 1:{
						System.out.println("Bill amount"+cbtotal);
						System.out.print("Enter the Bill Amount:");
						int user_bill=sc.nextInt();
						if (cbtotal==user_bill)
						{
							System.out.print("\t\t\tGenereting OTP:");
							int system_otp=(int)(Math.random()*999+999);
							Thread.sleep(3000);
							System.out.println(system_otp);
							System.out.print("\t\t\tEnter the otp:");
							int user_otp=sc.nextInt();
							if (system_otp==user_otp)
							{
								System.out.println("\t\t\tOrder Placed\nOrder will be delivered in 30 minutes");
							}
							else
							{
								System.out.println("Order not placed");
							}
						}
						else 
						{
							System.out.println("Amount in not Matching");
						}
						break;}//gpay
					case 2:{
						
						System.out.println("Bill amount"+cbtotal);
						System.out.print("Enter the Bill Amount:");
						int user_bill=sc.nextInt();
						if (cbtotal==user_bill)
						{
							System.out.print("\t\t\tGenereting OTP:");
							int system_otp=(int)(Math.random()*999+999);
							Thread.sleep(3000);
							System.out.println(system_otp);
							System.out.print("\t\t\tEnter the otp:");
							int user_otp=sc.nextInt();
							if (system_otp==user_otp)
							{
								System.out.println("\t\t\tOrder Placed\nOrder will be delivered in 30 minutes");
							}
							else
							{
								System.out.println("Order not placed");
							}
						}
						else 
						{
							System.out.println("Amount in not Matching");
						}
						break;}//phone pay
					default:{
						System.out.println("Wrong payament selection");
						break;}
					
					}
				}
				else
				{
					break;
				}
				break;}//dhosa
			default:{
				System.out.println("No food found");
				break;}
			}
			break;}//4.A2B					
		default:{
			System.out.println("Hotel not fount");
		 break;}
		}
	}
}
