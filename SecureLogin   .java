import java.util.scanner;
public class SecureLogin{
public static void main(String[] args) {
Scanner sc = new Scanner(System.in);
string correctUsername="admin";
string correctPassword="Admin@123";
int maxAttemts=5;
int attempts=0;
Boolean loggedIn=false;

while(attemps < maxAttempts && loggedIn)
{
System.out.print("Username:");
String username=sc.nextLine();
System.out.print("Password:");
String password=sc.nextLine();
if(username.equals(correctUsername)&&password.equals(correctPassword)){
loggedIn=true;
System.out.println("Login Successful");
}
else{
attempts++;
System.out.println("Invalid credentials");
System.out.println("Attempts remaining:"+(maxAttempts-attempts));
}
}
if(!loggedIn){
System.out.println("Account locked due to repeated failed attempts");
	
}
sc.close();
}
}	
	
