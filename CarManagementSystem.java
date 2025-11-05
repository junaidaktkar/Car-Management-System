package com.carmanagementsys;

import java.util.ArrayList;
import java.util.Scanner;


//Admin Panel
//Abstraction for Admin 

@FunctionalInterface
interface AdminLogin {
	public final int adminId = 101;
	public final String adminPassword = "Admin@1";

	public void Adminlogin();

}

//Implementation for Admin
class LoginImplement implements AdminLogin {
	Scanner sc = new Scanner(System.in);

	// Admin Login module
	@Override
	public void Adminlogin() {
		System.out.print("Enter Admin ID : ");
		int loginId = sc.nextInt();
		System.out.print("Enter Admin Password : ");
		String loginPassword = sc.next();

		if (adminId == loginId && adminPassword.equals(loginPassword)) {
			System.out.println("🎉 Admin Login Successful\n");
		} else {
			System.err.println("❌ Invaild Admin Details");
			Adminlogin();
		}
	}
}

//Admin Main Menu
//Abstraction for Admin Main menu
interface AdminPanel {

	public void addRentalCars();

	public void addSalesCars();

	public void removeCars();

	public void viewAllCars();

	public void viewAllUsers(Login login);

	public void viewTransactions();

}

class AdminPanelImplenmentation implements AdminPanel {
	CarsList carslist;
	Scanner sc = new Scanner(System.in);

	public AdminPanelImplenmentation(CarsList carslist) {
		this.carslist = carslist; // Inject the same CarsList object
	}

	@Override
	public void addRentalCars() {
		System.out.println("Enter car name to add in rental : ");
		String newRentalCar = sc.nextLine();
		carslist.rentalCars.add(newRentalCar);
		System.out.println("✅ Car '" + newRentalCar + "' added successfully!");

	}

	@Override
	public void addSalesCars() {
		System.out.println("Enter car name to add in Sales : ");
		String newSalesCar = sc.nextLine();
		carslist.salescars.add(newSalesCar);
		System.out.println("✅ Car '" + newSalesCar + "' added successfully!");

	}

	@Override
	public void removeCars() {

		System.out.println("1. Sales Car Remove");
		System.out.println("2. Rental Car Remove");
		System.out.print("Enter your choice: ");
		int choice = sc.nextInt();
		sc.nextLine(); // ✅ Consume leftover newline

		if (choice == 1) {
			carslist.displaySalesCars();
			System.out.print("\nEnter Car ID to Remove (Sales): ");
			int remove = sc.nextInt();
			boolean removed = false;

			for (int i = 0; i < carslist.salescars.size(); i++) {
				if (remove == i) {
					carslist.salescars.remove(i);
					removed = true;
					break;
				}
			}

			if (removed)
				System.err.println(
						"🗑️ " + "Car ID: " + remove + " " + carslist.salescars.get(remove) + " removed successfully!");

			else
				System.out.println("❌ Car not found in sales list!");

		} else if (choice == 2) {
			carslist.displayRentalCars();
			System.out.print("\nEnter Car Id to Remove (Rental): ");
			int remove = sc.nextInt(); // Index of car

			boolean removed = false;
			// Index comparison
			for (int i = 0; i < carslist.rentalCars.size(); i++) {
				if (remove == i) {
					carslist.rentalCars.remove(i);
					removed = true;
					break;
				}
			}

			if (removed) {
				System.err.println("🗑️ " + "Car ID: " + remove + " " + carslist.rentalCars.get(remove)
						+ " removed successfully!");

			} else {
				System.out.println("❌ Car not found in rental list!");
			}
		} else {
			System.out.println("❌ Invalid choice Enter Correct");
			removeCars();
		}
	}

	@Override
	public void viewAllCars() {
		carslist.displayRentalCars();
		carslist.displaySalesCars();
	}

	@Override
	public void viewAllUsers(Login login) {
		System.out.println("👥 Viewing All User :");
		login.getUserList();
	}

	@Override
	public void viewTransactions() {
		System.out.println("========💳 All Transactions =========");
		if(Payment.purchaseTransaction.isEmpty()) {
			System.out.println("💳 No  Transactions Yet!");
		}else {
		for(int i=0;i<Payment.purchaseTransaction.size();i++) {
			System.out.println(Payment.purchaseTransaction.toString());
		}
		}
//		System.out.println("=========Rental Cars==========");
//		if(Payment.returnCar.isEmpty()) {
//			System.out.println("💳 No Rent Yet!");
//		}else {
//		for(int i=0;i<Payment.returnCar.size();i++) {
//			System.out.println(Payment.returnCar.toString());
//		}
//		}
	}

}

class Helper {
	CarsList carslist = new CarsList();

	Helper(CarsList carslist) {
		this.carslist = carslist;
	}

	AdminPanel adminpanel = new AdminPanelImplenmentation(carslist);

	public void addRental() {
		adminpanel.addRentalCars();
	}

	public void addSales() {
		adminpanel.addSalesCars();
	}

	public void removeCars() {
		adminpanel.removeCars();
	}

	public void viewAllCars() {
		adminpanel.viewAllCars();
	}

	public void viewAllUsers(Login login) {
		adminpanel.viewAllUsers( login);
	}

	public void viewTransations() {
		adminpanel.viewTransactions();
	}
}

class CarsList {
	ArrayList<String> rentalCars = new ArrayList<>();
	ArrayList<String> salescars = new ArrayList<>();
	 private boolean initialized = false; // ✅ prevent re-adding cars

	    public CarsList() {
	        if (!initialized) { // ✅ run only once
	            loadCars();
	            loadRentCars() ;
	            initialized = true;
	        }
	    }
	 public void loadCars() {
	        salescars.add("Maruti Suzuki Swift | Tank :20Liters  |  ₹ 1,00,000.00");
	        salescars.add("Hyundai i20         | Tank :20Liters  |  ₹ 1,00,000.00");
	        salescars.add("Tata Nexon          | Tank :20Liters  |  ₹ 1,00,000.00");
	        salescars.add("Honda Amaze         | Tank :20Liters  |  ₹ 1,00,000.00");
	        salescars.add("Toyota Glanza       | Tank :20Liters  |  ₹ 1,00,000.00");
	        salescars.add("Kia Sonet           | Tank :20Liters  |  ₹ 1,00,000.00");
	        salescars.add("Maruti Suzuki Baleno| Tank :20Liters  |  ₹ 1,00,000.00");
	        salescars.add("Hyundai Venue       | Tank :20Liters  |  ₹ 1,00,000.00");
	        salescars.add("Tata Altroz         | Tank :20Liters  |  ₹ 1,00,000.00");
	        salescars.add("Renault Kiger       | Tank :20Liters  |  ₹ 1,00,000.00");

//	        salescars.addAll(salescars);
	    }
	 public void loadRentCars() {
		 	rentalCars.add("Maruti Suzuki Swift");
			rentalCars.add("Hyundai i20");
			rentalCars.add("Tata Nexon");
			rentalCars.add("Honda Amaze");
			rentalCars.add("Toyota Glanza");
			rentalCars.add("Kia Sonet");
			rentalCars.add("Maruti Suzuki Baleno");
			rentalCars.add("Hyundai Venue");
			rentalCars.add("Tata Altroz");
			rentalCars.add("Renault Kiger");
			
//			rentalCars.addAll(rentalCars);
	 }
	 
	// rental Cars
	public void displayRentalCars() {
		System.err.println("\nRental Cars");
		
		// Loop for Rental Cars
		for (int i = 0; i < rentalCars.size(); i++) {
			System.out.println(i + ". " + rentalCars.get(i));
		}

	}

	// Sales cars
	public void displaySalesCars() {
		System.err.println("\nSales Cars : ");
		int i = 0;
		for (String salescarsstring : salescars) {
			System.out.print(i + ". " + salescarsstring);
			System.out.println();
			i++;

		}
	}
}


public class CarManagementSystem {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		SignUp signup = new SignUp();                         // single object these object will only be shared
		Login login = new Login(); 							 // single object
		LoginImplement loginimplement = new LoginImplement(); // single object
		CarsList carslist = new CarsList();					 // single object
		Helper helper = new Helper(carslist); 				// Helper class for admin implementation
		AdminPanelImplenmentation adminPanelImplenmentation = new AdminPanelImplenmentation(carslist);

		boolean status = true;
		while (status) {
			System.err.println("\n=============== Welcome to XD Cars ===============");
			System.out.println("1. User Panel Sign Up");
			System.out.println("2. User Login");
			System.out.println("3. Admin Panel");
			System.out.println("4. Exit");

			int choice = sc.nextInt();
			switch (choice) {
			case 1:
				signup.signUp(); // SignUp
				login.loginPage(signup); // login with same user details

				UserPanelCalling userCalling=new UserPanelCalling(carslist);
				break;
			case 2:
				login.loginPage(signup); // Login fail without sign up
				break;
			case 3:
				System.err.println("\n====Admin Login====");
				loginimplement.Adminlogin();
				
				boolean adminStatus = true;
				while (adminStatus) {
					System.out.println("\n===Welcome to Admin Panel===");
					System.out.println("1.Add Rentel Cars");
					System.out.println("2.Add Sales Cars");
					System.out.println("3.Remove Cars");
					System.out.println("4.View All cars");
					System.out.println("5.View All Users");
					System.out.println("6.View all transactions");
					System.out.println("7.Exit");

					System.out.print("Enter Your Choice :");
					int adminchoice = sc.nextInt();
					switch (adminchoice) {
					case 1:
						helper.addRental();
						break;
					case 2:
						helper.addSales();
						break;
					case 3:
						helper.removeCars();
						break;

					case 4:
						helper.viewAllCars();
						break;

					case 5:
						helper.viewAllUsers(login);
						break;

					case 6:
						helper.viewTransations();
						break;
					case 7:
						adminStatus = false;
						break;
					default:
						System.err.println("❌ Invalid Choice Try Again!");

					}
				}
				break;
			case 4:
				System.out.println("👋 Exiting System... Thank You!");
//				System.exit(0);
				status = false;
				break;
			default:
				System.err.println("❌Invalid Choice");
			}
		}
		
	}
}
