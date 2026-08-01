import java.util.Scanner;
public class atm_machine
{
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("\nEnter Your Current Balance :");
		double balance = sc.nextDouble();
		int choice;
		do{
		    System.out.println("\n    ATM MENU");
			System.out.println("------------------");
		    System.out.println("1. Check Balance");
		    System.out.println("2. Deposit");
		    System.out.println("3. Withdraw");
		    System.out.println("4. Exit");
		    System.out.print("\nEnter Choice : ");
		    choice = sc.nextInt();
		    switch(choice){
		        case 1: System.out.println("Balance ="+" "+balance);
		        break;
		        case 2: System.out.print("Enter Deposit Amount :");
		        double deposit = sc.nextDouble();
		        balance+=deposit;
		        System.out.println("Deposit Successful !");
		        break;
		        case 3: System.out.print("Enter Withdraw Amount :");
		        double withdraw = sc.nextDouble();
		        if(withdraw<balance){
		        balance-=withdraw;
		        System.out.println("Withdraw Successful !");
		        }
		        else{
		            System.out.println("Insufficent Balance !");
		        }
		        break;
		        case 4: System.out.println("Thank You");
		        break;
		        default:System.out.println("Invalid Choice !");
		        break;
		        }
		        
		    }
		while(choice!=4);
        sc.close();
	}
}
