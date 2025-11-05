package com.carmanagementsys;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

//User Panel 
interface UserPanel {
	void PurchaseCars();

	void rentalCars();

	void returnCar();

	void transactionHistory();

	void customerSupport();

}

class UserPanelImplimentation implements UserPanel {

	CarsList carslist = new CarsList();
	Scanner sc = new Scanner(System.in);

	UserPanelImplimentation(CarsList carslist) {
		this.carslist = carslist; // injecting same object reference
	}

	@Override
	public void PurchaseCars() {
		carslist.displaySalesCars();
		System.out.println("\nEnter Car ID if U want to Buy Or else enter -0 : ");
		int id = sc.nextInt();
		if (id >0) {
			if (id < carslist.salescars.size()) {
				for (int i = 0; i < carslist.salescars.size(); i++) {
					if (id == i) {
						System.out.println("Your Selected Car is: " + carslist.salescars.get(i));
						Payment.generateBil();
						carslist.salescars.remove(id);
						break;
					}
				}
			} else {
				System.out.println("❌ Invalid Car ID ! Plz Enter Correct Id ");
				PurchaseCars();
			}

		} else {
			System.err.println("🥲 Sorry for not having better Options visit again");
		}
	}

	@Override
	public void rentalCars() {
		System.err.println("\n======These Cars Rent 2000/ PER DAY / 24Hrs========");
		carslist.displayRentalCars();
		System.out.println("\nEnter Car ID OR to cancel enter -0 : ");
		int id = sc.nextInt();
		if (id > 0) {
			if (id < carslist.rentalCars.size()) {
				for (int i = 0; i < carslist.rentalCars.size(); i++) {
					if (id == i) {
						System.out.println("Your Selected Car is: " + carslist.rentalCars.get(i));
						Payment.rentBill();
						Payment.returnCar.add(carslist.rentalCars.get(id));
						carslist.rentalCars.remove(id);
//						String returnCars=carslist.rentalCars.get(i);
						break;
					}
				}
			} else {
				System.out.println("❌ Invalid Car ID ! Plz Enter Correct Id ");
				PurchaseCars();
			}

		} else {
			System.err.println("🥲 Sorry for not having better Options visit again");
		}
	}
		


	@Override
	public void returnCar() {
	 String date=PurchaseTransaction.dateTime;
		System.err.println("\n========Return Cars========");
		for(int i=0;i<Payment.returnCar.size();i++) {
			if(Payment.returnCar.isEmpty()) {
				System.out.println("❌ NO Rent Car yet!");
				return;
			}
			System.out.println("Your Return Cars : "+i+". "+Payment.returnCar.get(i));
			System.out.println("Car Taken on : "+date);
			System.out.print("Enter Car ID to Return : ");
			int id=sc.nextInt();
			sc.nextLine();
			if(i==id) {
				System.out.println("🚗 Car Return Successfully !");
				Payment.returnCar.remove(id);
				break;
			}else {
				System.out.println("❌ Invalid Car Id ! Try Again");
				returnCar();
			}
			
		}
		

	}

	@Override
	public void transactionHistory() {
		Payment.showTransaction();

	}

	@Override
	public void customerSupport() {
		  System.out.println("\n😊 Feel Free to ask any Query");
		  System.out.println("☎️ Contact Support: 1800-123-456 | ✉️ help@xdcars.com");

	}
}


//Recording All Transaction
class PurchaseTransaction{
	String customerName;
	String phoneNumber;
	String carName;
	double basePrice;
	double taxAmount;
	double totalAmount;
	String paymentMethod;
    static  String dateTime;
    String aadharNo;
    double rentPrice;
    int days;
    boolean isRental;

    //Constructor for Sales Cars
    public PurchaseTransaction(String customerName,String phoneNumber,String carName,double basePrice,double taxAmount,double totalAmount,String paymentMethod) {
    	this.customerName = customerName;
        this.phoneNumber = phoneNumber;
        this.carName = carName;
        this.basePrice = basePrice;
        this.taxAmount = taxAmount;
        this.totalAmount = totalAmount;
        this.paymentMethod = paymentMethod;
        this.dateTime=LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
        this.isRental = false;
        
    }
    
      
	@Override
    public String toString() {
        return "\n🧾 Transaction Details:-" +
               "\n👤 Customer    : " + customerName +
               "\n📞 Phone       : " + phoneNumber +
               "\n🚗 Car         : " + carName +
               "\n💵 Base Price  : ₹" + basePrice +
               "\n💰 Tax         : ₹" + taxAmount +
               "\n🧮 Total       : ₹" + totalAmount +
               "\n💳 Payment Mode: " + paymentMethod +
               "\n📅 Date	     : " + dateTime +
               "\n☑️ Status      :  Completed "+
               "\n-------------------------------------------";
    }
    
	//Constructor for rental cars
	 public PurchaseTransaction(String customerName,String phoneNumber,String aadharNo,String carName,int days,double rentPrice,double totalAmount,String paymentMethod) {
	    	this.customerName = customerName;
	        this.phoneNumber = phoneNumber;
	        this.aadharNo=aadharNo;
	        this.carName = carName;
	        this.days = days;
	        this.rentPrice = rentPrice;
	        this.totalAmount = totalAmount;
	        this.paymentMethod = paymentMethod;
	        this.dateTime=LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss"));
	        this.isRental = true;
	    } 
	 
    
    public String toRentalString() {
        return "\n🧾 Transaction Details:-" +
               "\n👤 Customer    : " + customerName +
               "\n📞 Phone       : " + phoneNumber +
               "\n🧒 Aadhar No   : " + aadharNo+
               "\n🚗 Car         : " + carName +
               "\n⏰ Days        : " + days+
               "\n⏰ Rent Price/24H: "+rentPrice+
               "\n🧮 Total       : ₹" + totalAmount +
               "\n💳 Payment Mode: " + paymentMethod +
               "\n📅 Date	    : " + dateTime +
               "\n☑️ Status      :  Completed "+
               "\n-------------------------------------------";
    }
}



class Payment {
	private static final double gstPercent = 10.0;
	private static final double rentPrice = 2000.0;
	static Scanner sc = new Scanner(System.in);
	static ArrayList<PurchaseTransaction> purchaseTransaction=new ArrayList<>();
	static ArrayList<String> returnCar=new ArrayList<>();
	
	
	public static void generateBil() {
		System.out.println("\n===================🧾 BILL DETAILS ===================");
		System.out.print("Enter Customer Name: ");
		String customername = sc.nextLine();

		System.out.print("Enter Ph.no        : ");
		String customerPh = sc.nextLine(); // use String instead of int

		System.out.print("Enter Car Name     : ");
		String carName = sc.nextLine();

		System.out.print("Enter Car Price    : ");
		double carAmount = sc.nextDouble();

		double taxAmount = (carAmount * gstPercent) / 100;
		double totalAmount = carAmount + taxAmount;

		System.out.println("\nBase Price         : ₹" + carAmount);
		System.out.println("GST " + gstPercent + "%          : ₹" + taxAmount);
		System.out.println("----------------------------------------------------------");
		System.err.println("TOTAL (₹)          : ₹" + totalAmount);
		System.out.println("==========================================================");

		System.out.println("\nSelect Payment Method");
		System.out.println("1. 💵 Cash");
		System.out.println("2. 📱 PhonePe");
		System.out.println("3. 💰 PayTM");
		System.out.println("4. 🔗 UPI");
		System.out.print("Enter Your Payment Mode : ");
		
		int choice = sc.nextInt();
		String paymentMode = "";
		for (int i = 1; i <=choice ; i++) {
			if (choice == 1) {
				paymentMode += "cash";
				break;

			} else if (choice == 2) {
				paymentMode += "PhonePe";
				break;
				
			} else if (choice == 3) {
				paymentMode += "PayTM";
				break;
				
			} else if (choice == 4) {
				paymentMode += "UPI";
				break;
				
			}
		}
		switch (choice) {
		case 1:
			System.out.println("\n✅ Payment Successful via Cash !");
			System.out.println("🎉 Thank you, for choosing XD Cars!");
			System.out.println("==================================================\n");
			break;
		case 2:
			phonePe();
			break;
		case 3:
			payTM();
			break;
		case 4:
			UPI();
			break;
		default:
			System.out.println("❌ Invalid Payment Mode");
			generateBil();
			break;

		}
		purchaseTransaction.add(new PurchaseTransaction(customername,customerPh, carName,carAmount,taxAmount,totalAmount,paymentMode));
				
	}

	public static void rentBill() {
		System.out.print("Enter the number of days you want to rent the car: ");
		int days=sc.nextInt();
		 sc.nextLine(); // Consume leftover newline
		System.out.println("\n===================🧾 BILL DETAILS ===================");
		System.out.print("Enter Customer Name: ");
		String customername = sc.nextLine();

		System.out.print("Enter Ph.no        : ");
		String customerPh = sc.nextLine(); // use String instead of int
		
		System.out.print("Enter Aadhar No    : ");
		String aadhar=sc.nextLine();

		System.out.print("Enter Car Name     : ");
		String carName = sc.nextLine();

		double totalAmount = days * rentPrice;

		System.out.println("\nRent Price         : ₹" + rentPrice);
		System.out.println("Days              : "+days);
		System.out.println("----------------------------------------------------------");
		System.out.println("TOTAL (₹)          : ₹" + totalAmount);
		System.out.println("==========================================================");

		System.out.println("\nSelect Payment Method");
		System.out.println("1. 💵 Cash");
		System.out.println("2. 📱 PhonePe");
		System.out.println("3. 💰 PayTM");
		System.out.println("4. 🔗 UPI");
		System.out.print("Enter Your Payment Mode : ");
		
		int choice = sc.nextInt();
		 sc.nextLine(); // Consume leftover newline
		String paymentMode = "";
		for (int i = 1; i <=choice ; i++) {
			if (choice == 1) {
				paymentMode += "cash";
				break;

			} else if (choice == 2) {
				paymentMode += "PhonePe";
				break;
				
			} else if (choice == 3) {
				paymentMode += "PayTM";
				break;
				
			} else if (choice == 4) {
				paymentMode += "UPI";
				break;
				
			}
		}
		switch (choice) {
		case 1:
			System.out.println("\n✅ Payment Successful via Cash !");
			System.out.println("🎉 Thank you, for choosing XD Cars!");
			System.out.println("==================================================\n");
			break;
		case 2:
			phonePe();
			break;
		case 3:
			payTM();
			break;
		case 4:
			UPI();
			break;
		default:
			System.out.println("❌ Invalid Payment Mode");
			generateBil();
			break;

		}

		purchaseTransaction.add(new PurchaseTransaction(customername,customerPh,aadhar, carName,days,rentPrice,totalAmount,paymentMode));
//		rentTransaction.add(new RentTransaction(customername,customerPh,aadhar, carName,days,rentPrice,totalAmount,paymentMode));
	}
	
	
	private static void phonePe() {
		Random random = new Random();
		int OTP = random.nextInt(1000, 10000);
		System.out.println("\n=========PhonePe========");
		System.err.println("OTP: " + OTP);
		System.out.print("Enter OTP to Confirm Payment: ");
		int confirmOtp = sc.nextInt();
		if (OTP == confirmOtp) {
			System.out.println("\n✅ Payment Successful via PhonePe !");
			System.out.println("🎉 Thank you, for choosing XD Cars!");
			System.out.println("==================================================\n");
		} else {
			System.out.println("❌ Invalid OTP ! Try Again ");
			phonePe();
		}

	}

	private static void payTM() {
		Random random = new Random();
		int OTP = random.nextInt(1000, 10000);
		System.out.println("\n=========PayTm========");
		System.err.println("OTP: " + OTP);
		System.out.print("Enter OTP to Confirm Payment: ");
		int confirmOtp = sc.nextInt();
		if (OTP == confirmOtp) {
			System.out.println("\n✅ Payment Successful via PayTM !");
			System.out.println("🎉 Thank you, for choosing XD Cars!");
			System.out.println("==================================================\n");
		} else {
			System.out.println("❌ Invalid OTP ! Try Again ");
			payTM();
		}
	}

	private static void UPI() {
		Random random = new Random();
		int OTP = random.nextInt(1000, 10000);
		System.err.println("OTP: " + OTP);
		System.out.println("\n=========UPI========");
		System.out.print("Enter OTP to Confirm Payment: ");
		int confirmOtp = sc.nextInt();
		if (OTP == confirmOtp) {
			System.out.println("\n✅ Payment Successful via UPI !");
			System.out.println("🎉 Thank you, for choosing XD Cars!");
			System.out.println("==================================================\n");
		} else {
			System.out.println("❌ Invalid OTP ! Try Again ");
			UPI();
		}
	}
	
	//Showing All Transaction
	
	public static void showTransaction() {
	    if (purchaseTransaction.isEmpty()) {
	        System.out.println("❌ No Transactions Yet !");
	        return;
	    }

	    System.out.println("\n======Purchase Transactions=======");
	    boolean hasPurchase = false;
	    for (PurchaseTransaction t : purchaseTransaction) {
	        if (!t.isRental) {
	            System.out.println(t);
	            hasPurchase = true;
	        }
	    }
	    if (!hasPurchase) System.out.println("❌ No Purchase Transactions Yet !");

	    System.out.println("\n=====Rental Cars Transaction======");
	    boolean hasRental = false;
	    for (PurchaseTransaction t : purchaseTransaction) {
	        if (t.isRental) {
	            System.out.println(t.toRentalString());
	            hasRental = true;
	        }
	    }
	    if (!hasRental) System.out.println("❌ No Rental Transactions Yet !");
	}

}


 class UserPanelCalling {

	CarsList carslist = new CarsList();
	UserPanel userPanel = new UserPanelImplimentation(carslist);

	UserPanelCalling(CarsList carslist) {
		this.carslist = carslist;
		UserCalling();
	}

	public void UserCalling() {
		System.err.println("\n=======🎊 WELCOME TO XD CARS 🎊========");
		Scanner sc = new Scanner(System.in);
		boolean status = true;
		while (status) {
			System.out.println("\n-->1.Purchase Cars");
			System.out.println("-->2.Rental Cars");
			System.out.println("-->3.Return car");
			System.out.println("-->4.Transaction History");
			System.out.println("-->5.customer Support");
			System.out.println("-->6.Exit");
			System.out.print("Enter your choice : ");

			int choice = sc.nextInt();
			switch (choice) {
			case 1:
				userPanel.PurchaseCars();
				break;
			case 2:
				userPanel.rentalCars();
				break;
			case 3:
				userPanel.returnCar();
				break;
			case 4:
				userPanel.transactionHistory();
				break;
			case 5:
				userPanel.customerSupport();
				break;
			case 6:
				System.out.println("👋 Exiting System... Thank You!");
//				System.exit(0);
				status = false;
				break;
			default:
				System.err.println("❌ Invalid choice Try Again !");
				UserCalling();
				break;

			}

		}
	}
}
