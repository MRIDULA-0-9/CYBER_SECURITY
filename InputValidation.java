import java.util.Scanner;
public  class InputValidation{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter your name:");
		String input=sc.nextLine();
		String name=input.trim();
		name=name.replaceAll("[\\p{Cntrl}]","");
		if(name.isEmpty()){
			System.out.println("Invalid input: Name is empty");
		}
		else if(name.length()>50){
			System.out.println("Invalid input: Name is too long");
		}
		else if(!name.matches("[\\p{L}.'-]+")){
			System.out.println("Invalid input: Use letters and spaces only");
		}
		else{
			System.out.println("Valid name:"+ name);
		}
		sc.close();
	}
}