import java.util.*;
class Contact{
	//--------------Attributes-------------------------//
	
	private String contactId;
	private String name;
	private String phoneNumber;
	private String company;
	private double salary;
	private String birthDay;
	
	//-------------------Default Constructor-------------------//
	
	Contact(){
		contactId = null;
		name = null;
		phoneNumber = null;
		company = null;
		salary = 0.0;
		birthDay = null;
	}
	//-----------------Parameterized Constructor------------------//
	
	Contact(String contactId, String name, String phoneNumber, String company, double salary, String birthDay){
		this.contactId = contactId;
		this.name = name;
		this.phoneNumber = phoneNumber;
		this.company = company;
		this.salary = salary;
		this.birthDay = birthDay;
	}
	//------------Getters & Setters-----------------//
	
	public void setContactId(String contactId){
		this.contactId = contactId;	
	}
	
	public String getContactId(){
		return contactId;
	}
	
	public void setName(String name){
		this.name = name;	
	}
	
	public String getName(){
		return name;
	}
	
	public void setPhoneNumber(String phoneNumber){
		this.phoneNumber = phoneNumber;	
	}
	
	public String getPhoneNumber(){
		return phoneNumber;
	}
	
	public void setCompany(String company){
		this.company = company;	
	}
	
	public String getCompany(){
		return company;
	}
	
	public void setSalary(double salary){
		this.salary = salary;	
	}
	
	public double getSalary(){
		return salary;
	}
	
	public void setBirthDay(String birthDay){
		this.birthDay = birthDay;	
	}
	
	public String getBirthDay(){
		return birthDay;
	}
}

class IfriendContactOrganizer{
	private static Contact[] contactArray = new Contact[0];
	
	public static void main(String args[]){
		homePage();
	}
	
	//-------------[01] ADD Contacts Section---------------//
	public static void addContacts(){
		Scanner input = new Scanner(System.in);
		String line = String.format("+---------------------------------------------------------------+");
		String heading = String.format("|%42s%22s","ADD Contact to the list","|");
		System.out.println(line);
		System.out.println(heading);
		System.out.println(line+"\n\n");
		
		String contactID = genarateCustomerID();
		
		System.out.println("  "+contactID);
		System.out.println("=========\n\n");
		
		System.out.print("Name         		: ");
		String name = input.next();
		
		D1:do{
			
			System.out.print("Phone Number 		: ");
			String phoneNumber = input.next();
				
				//phone number Validation
				if(phoneNumber.length() != 10 || phoneNumber.charAt(0) != '0'){
					System.out.println("\n\tInvalid Phone Number...\n");
					
					System.out.print("Do you want to add phone number again (Y/N) : ");
					char option = input.next().charAt(0);
					D2:do{
						if(option == 'Y' || option == 'y'){
							continue D1;
						}else if(option == 'N' || option == 'n'){
							clearConsole();
							homePage();
						}else{
							System.out.println("\n\tInvalid Option...\n\t\tPlease Re-Enter...");
							continue D2;
						}
					}while(true);
				}else{
					System.out.print("Company Name    	: ");
					String companyName = input.next();
					
					D3:do{	
						System.out.print("Salary     		: ");
						double salary = input.nextDouble();
						
						//salary Validation
						if(salary < 0){
							System.out.println("\n\tInvalid Salary....\n\t\tPlease Re-Enter Valid Salay....");
							continue D3;
						}else{
							D4:do{
								System.out.print("B'Day(YYYY-MM-DD) 	: ");
								String bDay = input.next();
								
								String sYear = bDay.substring(0,4);
								int year = Integer.parseInt(sYear);
								
								String sMonth = bDay.substring(5,7);
								int month = Integer.parseInt(sMonth);
								
								String sDay = bDay.substring(8,10);
								int day = Integer.parseInt(sDay);
								
								//Birthday Validation
								if((year <= 1950 || year >= 2016) || (month <= 0 || month > 12) || (day <= 0 || day > 31)){
									
									System.out.println("\n\tInvalid Birthday...\n");
					
									System.out.print("Do you want to input Birthday again (Y/N) : ");
									char option = input.next().charAt(0);
									D5:do{
										if(option == 'Y' || option == 'y'){
											continue D4;
										}else if(option == 'N' || option == 'n'){
											clearConsole();
											homePage();
										}else{
											System.out.println("\n\tInvalid Option...\n\t\tPlease Re-Enter...");
											continue D5;
										}
									}while(true);
								
								}else{
									Contact[] tempContactArray = new Contact[contactArray.length + 1];
									
									for(int i = 0; i < tempContactArray.length - 1; i++){
										tempContactArray[i] = contactArray[i];
									}
									
									contactArray = tempContactArray;
									
									
									contactArray[contactArray.length - 1] = new Contact(contactID,name,phoneNumber,companyName,salary,bDay);
									System.out.println("\n\tContact has been added Successfully...\n\n");
									askAddAnotherContact();
								} 
							}while(true);
						}
					}while(true);
				}
			} while(true);	
	}
	
	//-----------------Ask add another contact--------------//
	
	public static void askAddAnotherContact(){
		Scanner input = new Scanner(System.in);
		System.out.print("Do you want to add another Contact(Y/N): ");
		char option = input.next().charAt(0);
		D1:do{
			if(option == 'Y' || option == 'y'){
				clearConsole();
				addContacts();
			}else if(option == 'N' || option == 'n'){
				clearConsole();
				homePage();
			}else{
				System.out.println("\n\tInvalid option....Please Re-Enter....");
				continue D1;
			}
		}while(true);
	}
	
	//-------------[02] UPDATE Contacts Section---------------//
	public static void updateContact(){
		Scanner input = new Scanner(System.in);
		
		String line = String.format("+---------------------------------------------------------------+");
		String heading = String.format("|%41s%23s","UPDATE Contact","|");
		System.out.println(line);
		System.out.println(heading);
		System.out.println(line+"\n\n");
		
		System.out.print("Search Contact by Name or Phone Number - ");
		String nameOrphoneNumber = input.next();
		System.out.println("\n\n");
			
			boolean isHave = false;
			int index = 0;
			for(int i = 0; i < contactArray.length; i++){
					if((nameOrphoneNumber.equalsIgnoreCase(contactArray[i].getName()))||(nameOrphoneNumber.equalsIgnoreCase(contactArray[i].getPhoneNumber()))){
						index = i;
						isHave = true;
						System.out.println("\tContact ID		: "+contactArray[i].getContactId());
						System.out.println("\tName			: "+contactArray[i].getName());
						System.out.println("\tPhone Number		: "+contactArray[i].getPhoneNumber());
						System.out.println("\tCompany Name		: "+contactArray[i].getCompany());
						System.out.println("\tSalary			: "+contactArray[i].getSalary());
						System.out.println("\tB'Day(YYYY-MM-DD)	: "+contactArray[i].getBirthDay()+"\n\n");
					}
				}
				D1:do{
					if(isHave){
						System.out.println("What do you want to update....\n");
						
						System.out.println("\t[01] Name");
						System.out.println("\t[02] Phone Number");
						System.out.println("\t[03] Company Name");
						System.out.println("\t[04] Salary\n\n");
						
						System.out.print("Enter an option to continue -> ");
						int option = input.nextInt();
						
						if(option == 1){
							clearConsole();
							updateName(nameOrphoneNumber,index);
						}else if(option == 2){
							clearConsole();
							updatePhoneNumber(nameOrphoneNumber,index);
						}else if(option == 3){
							clearConsole();
							updateCompanyName(nameOrphoneNumber,index);
						}else if(option == 4){
							clearConsole();
							updateSalary(nameOrphoneNumber,index);
						}else{
							System.out.println("\n\tInvalid option....Please Re-Enter....\n");
							continue D1;
						}
						
					}else{
						System.out.println("\n\n\tSorry, no contact found for "+nameOrphoneNumber+"...\n\n");
						askUpdateAnotherContact();
					}
			}while(true);
	}
	
	//--------[i] Update Name------------//
	public static void updateName(String nORp,int N){
		Scanner input = new Scanner(System.in);
		
		String line = String.format("+---------------------------------------------------------------+");
		String heading = String.format("|%41s%23s","UPDATE Contact","|");
		System.out.println(line);
		System.out.println(heading);
		System.out.println(line+"\n\n");
		
		System.out.println("Search Contact by Name or Phone Number - "+nORp);
		System.out.println("\n\n");
		
		System.out.println("\tContact ID		: "+contactArray[N].getContactId());
		System.out.println("\tName			: "+contactArray[N].getName());
		System.out.println("\tPhone Number		: "+contactArray[N].getPhoneNumber());
		System.out.println("\tCompany Name		: "+contactArray[N].getCompany());
		System.out.println("\tSalary			: "+contactArray[N].getSalary());
		System.out.println("\tB'Day(YYYY-MM-DD)	: "+contactArray[N].getBirthDay()+"\n\n");
		
		System.out.println("  Update Name");
		System.out.println("===============\n\n");
		
		System.out.print("Input new name - ");
		String newName = input.next();
		
		contactArray[N].setName(newName);
		
		System.out.println("\n\n\tContact has been update succesfully...\n\n");
		askUpdateAnotherContact();
		
	}
	
	//--------[ii] Update Phone Number------------//
	public static void updatePhoneNumber(String nORp,int N){
		Scanner input = new Scanner(System.in);
		
		String line = String.format("+---------------------------------------------------------------+");
		String heading = String.format("|%41s%23s","UPDATE Contact","|");
		System.out.println(line);
		System.out.println(heading);
		System.out.println(line+"\n\n");
		
		System.out.println("Search Contact by Name or Phone Number - "+nORp);
		System.out.println("\n\n");
		
		System.out.println("\tContact ID		: "+contactArray[N].getContactId());
		System.out.println("\tName			: "+contactArray[N].getName());
		System.out.println("\tPhone Number		: "+contactArray[N].getPhoneNumber());
		System.out.println("\tCompany Name		: "+contactArray[N].getCompany());
		System.out.println("\tSalary			: "+contactArray[N].getSalary());
		System.out.println("\tB'Day(YYYY-MM-DD)	: "+contactArray[N].getBirthDay()+"\n\n");
		
		System.out.println("Search Contact by Name or Phone Number - "+nORp);
		System.out.println("\n\n");
		
		System.out.println("  Update Phone Number");
		System.out.println("=======================\n\n");
		
		D1:do{
			System.out.print("Input new Phone Number - ");
			String newPhoneNumber = input.next();
		
			
			//phone number Validation
			if(newPhoneNumber.length() != 10 || newPhoneNumber.charAt(0) != '0'){
				System.out.println("\n\tInvalid Phone Number...\n");
				
				System.out.print("Do you want to update phone number again (Y/N) : ");
				char option = input.next().charAt(0);
				D2:do{
					if(option == 'Y' || option == 'y'){
						continue D1;
					}else if(option == 'N' || option == 'n'){
						clearConsole();
						homePage();
					}else{
						System.out.println("\n\tInvalid Option...\n\t\tPlease Re-Enter...");
						continue D2;
					}
				}while(true);
			}else{
				contactArray[N].setPhoneNumber(newPhoneNumber);
		
				System.out.println("\n\n\tContact has been update succesfully...\n\n");
				askUpdateAnotherContact();	
			}
		}while(true);
	}
	
	//--------[iii] Update Company Name------------//
	public static void updateCompanyName(String nORp,int N){
		Scanner input = new Scanner(System.in);
		
		String line = String.format("+---------------------------------------------------------------+");
		String heading = String.format("|%41s%23s","UPDATE Contact","|");
		System.out.println(line);
		System.out.println(heading);
		System.out.println(line+"\n\n");
		
		System.out.println("Search Contact by Name or Phone Number - "+nORp);
		System.out.println("\n\n");
		
		System.out.println("\tContact ID		: "+contactArray[N].getContactId());
		System.out.println("\tName			: "+contactArray[N].getName());
		System.out.println("\tPhone Number		: "+contactArray[N].getPhoneNumber());
		System.out.println("\tCompany Name		: "+contactArray[N].getCompany());
		System.out.println("\tSalary			: "+contactArray[N].getSalary());
		System.out.println("\tB'Day(YYYY-MM-DD)	: "+contactArray[N].getBirthDay()+"\n\n");
		
		System.out.println("Search Contact by Name or Phone Number - "+nORp);
		System.out.println("\n\n");
		
		System.out.println("  Update Company Name");
		System.out.println("=======================\n\n");
		
		System.out.print("Input new Company Name - ");
		String newCompanyName = input.next();
	
		contactArray[N].setCompany(newCompanyName);
		
		System.out.println("\n\n\tContact has been update succesfully...\n\n");
		askUpdateAnotherContact();		
	}
	
	//--------[iv] Update Salary------------//
	public static void updateSalary(String nORp,int N){
		Scanner input = new Scanner(System.in);
		
		String line = String.format("+---------------------------------------------------------------+");
		String heading = String.format("|%41s%23s","UPDATE Contact","|");
		System.out.println(line);
		System.out.println(heading);
		System.out.println(line+"\n\n");
		
		System.out.println("Search Contact by Name or Phone Number - "+nORp);
		System.out.println("\n\n");
		
		System.out.println("\tContact ID		: "+contactArray[N].getContactId());
		System.out.println("\tName			: "+contactArray[N].getName());
		System.out.println("\tPhone Number		: "+contactArray[N].getPhoneNumber());
		System.out.println("\tCompany Name		: "+contactArray[N].getCompany());
		System.out.println("\tSalary			: "+contactArray[N].getSalary());
		System.out.println("\tB'Day(YYYY-MM-DD)	: "+contactArray[N].getBirthDay()+"\n\n");
		
		System.out.println("Search Contact by Name or Phone Number - "+nORp);
		System.out.println("\n\n");
		
		System.out.println("  Update Salary");
		System.out.println("=======================\n\n");
		
		D1:do{
			System.out.print("Input new Salary - ");
			double newSalary = input.nextDouble();
		
			
			//salary Validation
				if(newSalary < 0){
					System.out.println("\n\tInvalid Salary....\n\t\tPlease Re-Enter Valid Salay....");
					continue D1;
				}else{
					contactArray[N].setSalary(newSalary);
					System.out.println("\n\n\tContact has been update succesfully...\n\n");
					askUpdateAnotherContact();
				}
		}while(true);
	}
	
	//-----------------Ask update another contact--------------//
	
	public static void askUpdateAnotherContact(){
		Scanner input = new Scanner(System.in);
		System.out.print("Do you want to update another Contact(Y/N): ");
		char option = input.next().charAt(0);
		D1:do{
			if(option == 'Y' || option == 'y'){
				clearConsole();
				updateContact();
			}else if(option == 'N' || option == 'n'){
				clearConsole();
				homePage();
			}else{
				System.out.println("\n\tInvalid option....Please Re-Enter....");
				continue D1;
			}
		}while(true);
	}
	
	//-------------------Delete Contacts Section-------------------//
	
	public static void deleteContact(){
		Scanner input = new Scanner(System.in);
		
		String line = String.format("+---------------------------------------------------------------+");
		String heading = String.format("|%41s%23s","DELETE Contact","|");
		System.out.println(line);
		System.out.println(heading);
		System.out.println(line+"\n\n");
		
		System.out.print("Search Contact by Name or Phone Number - ");
		String nameOrphoneNumber = input.next();
		System.out.println("\n\n");
		
		boolean isHave = false;
		int deleteIndex = 0;
			for(int i = 0; i < contactArray.length; i++){
				if((nameOrphoneNumber.equalsIgnoreCase(contactArray[i].getName()))||(nameOrphoneNumber.equalsIgnoreCase(contactArray[i].getPhoneNumber()))){
					isHave = true;
					deleteIndex = i;
					System.out.println("\tContact ID		: "+contactArray[i].getContactId());
					System.out.println("\tName			: "+contactArray[i].getName());
					System.out.println("\tPhone Number		: "+contactArray[i].getPhoneNumber());
					System.out.println("\tCompany Name		: "+contactArray[i].getCompany());
					System.out.println("\tSalary			: "+contactArray[i].getSalary());
					System.out.println("\tB'Day(YYYY-MM-DD)	: "+contactArray[i].getBirthDay()+"\n\n");
				}
			}
		if(isHave){
			System.out.print("Do you want to delete this Contact (Y/N): ");
			char option = input.next().charAt(0);
			
			if(option == 'Y' || option == 'y'){
				Contact[] deleteContactArray = new Contact[contactArray.length - 1];
				
				int r = 0;
				for(int i = 0; i < contactArray.length; i++){
					if(i == deleteIndex){
						continue;
					}
						deleteContactArray[r] = contactArray[i];
						r++;
				}
				
				contactArray = deleteContactArray;
			}
			System.out.println("\n\tContact has been deleted successfully...\n\n");
			askDeleteAnotherContact();
		}else{
			System.out.println("\n\tcontact still has not been added to the system....\n\n");
			askDeleteAnotherContact();
		}
		
	}
	
	//-----------------Ask Delete another contact--------------//
	
	public static void askDeleteAnotherContact(){
		Scanner input = new Scanner(System.in);
		System.out.print("Do you want to delete another Contact(Y/N): ");
		char option = input.next().charAt(0);
		D1:do{
			if(option == 'Y' || option == 'y'){
				clearConsole();
				deleteContact();
			}else if(option == 'N' || option == 'n'){
				clearConsole();
				homePage();
			}else{
				System.out.println("\n\tInvalid option....Please Re-Enter....");
				continue D1;
			}
		}while(true);
	}
	
	//----------------SEARCH Contact---------------//
	
	public static void searchContact(){
		Scanner input = new Scanner(System.in);
		D1:do{
		String line = String.format("+---------------------------------------------------------------+");
		String heading = String.format("|%41s%23s","SEARCH Contact","|");
		System.out.println(line);
		System.out.println(heading);
		System.out.println(line+"\n\n");
		
		System.out.print("Search Contact by Name or Phone Number - ");
		String nameOrphoneNumber = input.next();
		System.out.println("\n\n");
		
			boolean isHave = false;
			for(int i = 0; i < contactArray.length; i++){
				
				if((nameOrphoneNumber.equalsIgnoreCase(contactArray[i].getName()))||(nameOrphoneNumber.equalsIgnoreCase(contactArray[i].getPhoneNumber()))){
					isHave = true;
					System.out.println("\tContact ID		: "+contactArray[i].getContactId());
					System.out.println("\tName			: "+contactArray[i].getName());
					System.out.println("\tPhone Number		: "+contactArray[i].getPhoneNumber());
					System.out.println("\tCompany Name		: "+contactArray[i].getCompany());
					System.out.println("\tSalary			: "+contactArray[i].getSalary());
					System.out.println("\tB'Day(YYYY-MM-DD)	: "+contactArray[i].getBirthDay()+"\n\n");
					askSearchAnotherContact();
				}
			}
				
				if(!isHave){
					System.out.println("\n\n\tNo contact foud for "+nameOrphoneNumber+"...\n\n");
					D2:do{
						System.out.print("Do you want to try a new search (Y/N) : ");
						char option = input.next().charAt(0);
						
						if(option == 'Y' || option == 'y'){
							clearConsole();
							continue D1;
						}else if(option == 'N' || option == 'n'){
							clearConsole();
							homePage();
						}else{
							System.out.println("\n\n\tInvalid Option...Please Re-Enter...");
							continue D2;
						}
					}while(true);
					
				}
			
		}while(true);

	}
	
	//-------------Ask search another contact------------//
	
	public static void askSearchAnotherContact(){
		Scanner input = new Scanner(System.in);
		System.out.print("Do you want to search another Contact(Y/N): ");
		char option = input.next().charAt(0);
		D1:do{
			if(option == 'Y' || option == 'y'){
				clearConsole();
				searchContact();
			}else if(option == 'N' || option == 'n'){
				clearConsole();
				homePage();
			}else{
				System.out.println("\n\tInvalid option....Please Re-Enter....");
				continue D1;
			}
		}while(true);
	}
	
	//------------------List contacts section---------------//
	
	public static void listContacts(){
		Scanner input = new Scanner(System.in);
		D1:do{
			String line = String.format("+---------------------------------------------------------------+");
			String heading = String.format("|%39s%25s","SORT Contact","|");
			System.out.println(line);
			System.out.println(heading);
			System.out.println(line+"\n\n");
			
			System.out.println("\t[01] Sorting by Name\n");
			System.out.println("\t[02] Sorting by Salary\n");
			System.out.println("\t[03] Sorting by Birthday\n\n");
			
			System.out.print("Enter an option to continue -> ");
			int sortOption = input.nextInt();
			
			if(sortOption == 1){
				clearConsole();
				sortByName();
			}else if(sortOption == 2){
				clearConsole();
				sortBySalary();
			}else if(sortOption == 3){
				clearConsole();
				sortByBirthday();
			}else{
				clearConsole();
				System.out.println("\n\tInvalid option....Please Re-Enter....\n");
			}
		}while(true);
	}
	
	//----------------[i] sort by name------------//
	public static void sortByName(){
		
		String line = String.format("+---------------------------------------------------------------+");
		String heading = String.format("|%39s%25s","List Contact by Name","|");
		System.out.println(line);
		System.out.println(heading);
		System.out.println(line+"\n\n");
		
		Contact[] sortContactArray = new Contact[contactArray.length];
		
		for(int i = 0; i < contactArray.length; i++){
			sortContactArray[i] = contactArray[i];
			
		}
		
		//------Sorting order by Name-----//
		for(int a = 0; a < sortContactArray.length - 1; a++){
			for(int b = a+1; b < sortContactArray.length; b++){
				if((sortContactArray[a].getName().charAt(0)) > (sortContactArray[b].getName().charAt(0))){
					Contact tN = sortContactArray[a];
					sortContactArray[a] = sortContactArray[b];
					sortContactArray[b] = tN;
				}
			}
		}
		
		String lineSNT = String.format("+---------------------------------------------------------------------------------------------------+");
		String headingSNT = String.format("%s%11s%3s%10s%8s%15s%4s%11s%5s%10s%5s%13s%5s","|","Contact ID","|","Name","|","Phone Number","|","Company","|","Salary","|","Birthday","|");
		System.out.println(lineSNT);
		System.out.println(headingSNT);
		System.out.println(lineSNT);
		
		for(int c = 0; c < sortContactArray.length; c++){
			String detailsSNT = String.format("%s%11s%3s%10s%8s%15s%4s%11s%5s%10.2f%5s%13s%5s","|",sortContactArray[c].getContactId(),"|",
																										sortContactArray[c].getName(),"|",
																										sortContactArray[c].getPhoneNumber(),"|",
																										sortContactArray[c].getCompany(),"|",
																										sortContactArray[c].getSalary(),"|",
																										sortContactArray[c].getBirthDay(),"|");
			System.out.println(detailsSNT);
			System.out.println(lineSNT);
		}
			System.out.println("\n");
			askGoToHomePage(); 
	}
	//----------------[ii] sort by salary------------//
	public static void sortBySalary(){
		
		String line = String.format("+---------------------------------------------------------------+");
		String heading = String.format("|%39s%25s","List Contact by Salary","|");
		System.out.println(line);
		System.out.println(heading);
		System.out.println(line+"\n\n");
		
		Contact[] sortContactArray = new Contact[contactArray.length];
		
		for(int i = 0; i < contactArray.length; i++){
			sortContactArray[i] = contactArray[i];
			
		}
		
		//------Sorting order by Salary-----//
		for(int a = 0; a < sortContactArray.length - 1; a++){
			for(int b = a+1; b < sortContactArray.length; b++){
				if(sortContactArray[a].getSalary() > sortContactArray[b].getSalary()){
					Contact tN = sortContactArray[a];
					sortContactArray[a] = sortContactArray[b];
					sortContactArray[b] = tN;
				}
			}
		}
		
		String lineSNT = String.format("+---------------------------------------------------------------------------------------------------+");
		String headingSNT = String.format("%s%11s%3s%10s%8s%15s%4s%11s%5s%10s%5s%13s%5s","|","Contact ID","|","Name","|","Phone Number","|","Company","|","Salary","|","Birthday","|");
		System.out.println(lineSNT);
		System.out.println(headingSNT);
		System.out.println(lineSNT);
		
		for(int c = 0; c < sortContactArray.length; c++){
			String detailsSNT = String.format("%s%11s%3s%10s%8s%15s%4s%11s%5s%10.2f%5s%13s%5s","|",sortContactArray[c].getContactId(),"|",
																										sortContactArray[c].getName(),"|",
																										sortContactArray[c].getPhoneNumber(),"|",
																										sortContactArray[c].getCompany(),"|",
																										sortContactArray[c].getSalary(),"|",
																										sortContactArray[c].getBirthDay(),"|");
			System.out.println(detailsSNT);
			System.out.println(lineSNT);
		}
			System.out.println("\n");
			askGoToHomePage(); 
	}
	
		//----------------[iii] sort by Birthday------------//
	public static void sortByBirthday(){
		
		String line = String.format("+---------------------------------------------------------------+");
		String heading = String.format("|%39s%25s","List Contact by Birthday","|");
		System.out.println(line);
		System.out.println(heading);
		System.out.println(line+"\n\n");
		
		Contact[] sortContactArray = new Contact[contactArray.length];
		
		for(int i = 0; i < contactArray.length; i++){
			sortContactArray[i] = contactArray[i];
			
		}
		
		//------Sorting order by Birthday-----//
		for(int a = 0; a < sortContactArray.length - 1; a++){
			for(int b = a+1; b < sortContactArray.length; b++){
				int year1 = Integer.parseInt(sortContactArray[a].getBirthDay().substring(0,4));
				int year2 = Integer.parseInt(sortContactArray[b].getBirthDay().substring(0,4));
				if(year1 > year2){
					Contact tN = sortContactArray[a];
					sortContactArray[a] = sortContactArray[b];
					sortContactArray[b] = tN;
				}
			}
		}
		
		String lineSNT = String.format("+---------------------------------------------------------------------------------------------------+");
		String headingSNT = String.format("%s%11s%3s%10s%8s%15s%4s%11s%5s%10s%5s%13s%5s","|","Contact ID","|","Name","|","Phone Number","|","Company","|","Salary","|","Birthday","|");
		System.out.println(lineSNT);
		System.out.println(headingSNT);
		System.out.println(lineSNT);
		
		for(int c = 0; c < sortContactArray.length; c++){
			String detailsSNT = String.format("%s%11s%3s%10s%8s%15s%4s%11s%5s%10.2f%5s%13s%5s","|",sortContactArray[c].getContactId(),"|",
																										sortContactArray[c].getName(),"|",
																										sortContactArray[c].getPhoneNumber(),"|",
																										sortContactArray[c].getCompany(),"|",
																										sortContactArray[c].getSalary(),"|",
																										sortContactArray[c].getBirthDay(),"|");
			
			System.out.println(detailsSNT);
			System.out.println(lineSNT);
		}
			System.out.println("\n");
			askGoToHomePage(); 
	}
	//-------------Ask go to home page----------//
	public static void askGoToHomePage(){
		Scanner input = new Scanner(System.in);
		System.out.print("Do you want to go Home Page(Y/N): ");
		char option = input.next().charAt(0);
		D1:do{
			if(option == 'Y' || option == 'y'){
				clearConsole();
				homePage();
			}else if(option == 'N' || option == 'n'){
				clearConsole();
				listContacts();
			}else{
				System.out.println("\n\tInvalid option....Please Re-Enter....");
				continue D1;
			}
		}while(true);
	}
	public static void homePage(){
		Scanner input = new Scanner(System.in);
		D1:do{
			System.out.println("\t/$$ /$$$$$$$$  /$$$$$$$   /$$$$$$  /$$$$$$$$  /$$    /$$ /$$$$$$$");
			System.out.println("\t|__/| $$______/| $$__  $$ |_  $$__/| $$______/| $$$ | $$| $$__  $$");
			System.out.println("\t /$$| $$       | $$  \\  $$  | $$   | $$       | $$$$| $$| $$  \\ $$");
			System.out.println("\t| $$| $$$$$    | $$$$$$$/   | $$   | $$$$$    | $$ $$ $$| $$  | $$");
			System.out.println("\t| $$| $$__/    | $$__  $$   | $$   | $$__/    | $$  $$$$| $$  | $$");
			System.out.println("\t| $$| $$       | $$  \\ $$   | $$   | $$       | $$\\  $$$| $$  | $$");
			System.out.println("\t| $$| $$       | $$  | $$  /$$$$$$ | $$$$$$$$ | $$ \\  $$| $$$$$$$/");
			System.out.println("\t|__/|__/       |__/  |__/ |______/ |_________/|__/  \\__/|_______/\n\n");
			
			System.out.println("  ______            _               _          ____                         _");
			System.out.println(" / _____|          | |             | |        / __ \\                       (_)");
			System.out.println("| |      ___  _ __ | |_ ___ _  ____| |_ ___  | |  | |_ __ __ _  ___ _ _ __  _ _________ _ __");
			System.out.println("| |     / _ \\| '_ \\| __/  _` |/ ___| __/ __| | |  | | '__/ _` |/  _` | '_ \\| |_   /  _ \\ '__|");
			System.out.println("| |____| (_) | | | | ||  |_| | |___| |_\\__ \\ | |__| | | | |_| |  |_| | | | | |/  /   __/ |");
			System.out.println(" \\______\\___/|_| |_|\\__\\___,_|\\____|\\__|___/  \\____/|_|  \\__, |\\___,_|_| |_|_/_____\\___|_|");
			System.out.println("                                                          __/ |");
			System.out.println("                                                         |___/\n");
			System.out.println("=============================================================================================\n\n");
			
			System.out.println("\t[01] ADD Contacts\n");
			System.out.println("\t[02] UPDATE Contacts\n");
			System.out.println("\t[03] DELETE Contacts\n");
			System.out.println("\t[04] SEARCH Contacts\n");
			System.out.println("\t[05] LIST Contacts\n");
			System.out.println("\t[06] EXIT \n");
			
			System.out.print("Enter an option to continue -> ");
			int option = input.nextInt();
			
			switch(option){
				case 1:
					clearConsole();
					addContacts();
					break;
				case 2:
					clearConsole();
					updateContact();
					break;
				case 3:
					clearConsole();
					deleteContact();
					break;
				case 4:
					clearConsole();
					searchContact();
					break;
				case 5:
					clearConsole();
					listContacts();
					break;
				case 6:
					clearConsole();
					System.out.println("Exited The System....");
					return;
				default:
					clearConsole();
					System.out.println("\n\tInvalid option....Please Re-Enter....");
					continue D1;
			}
		}while(true);
	}
	
	//------------non-functional features--------//
	
	//console clear
	public final static void clearConsole() {
        try {
            final String os = System.getProperty("os.name");
            if (os.contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (final Exception e) {
            e.printStackTrace();
            // Handle any exceptions.
        }
    }
    //contact ID genarator method
    public static String genarateCustomerID(){
		if(contactArray.length == 0){
			return "C0000";
		}else{
			String lastContactID = (contactArray[contactArray.length - 1]).getContactId().substring(1);
			int num = Integer.parseInt(lastContactID);
			return String.format("%s%04d","C",(num+1));
		}
	}
}
