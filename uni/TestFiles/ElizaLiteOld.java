import java.util.Scanner; 

//hello
public class ElizaLiteOld 
{ 
public static void main(String[] args) 
{ 
    // print out an initial greeting 
    System.out.println("Hello, how can I help you today?"); 
    // set up a scanner to take input from keyboard 
    Scanner scanner = new Scanner(System.in); 
    // get input from the user 
    String response = scanner.nextLine(); 
    // check input for key phrases 
    if (response.contains("I am")) 
    { 
    // replace 'my' with 'your' so as output is sensible 
    response = response.replace("my", "your"); 
    // calculate the character index to start the response string 
    int index = response.indexOf("I am"); 
    String context = response.substring(index + 4); 
    // respond using the replacement string 
    System.out.println("How long have you been" + context); 
    } else 
    { 
    // otherwise print out a default response 
    System.out.println("Tell me more about that"); 
    } // else 
    scanner.close(); 
    }// main 
    }