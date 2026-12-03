package IBHLQueues;

import java.util.PriorityQueue;
import java.util.Scanner;

public class CallCenter {

	public static void main(String[] args) {
		PriorityQueue<Call> calls = new PriorityQueue<Call>();

calls.offer(new Call("Internet not working", 5));
calls.offer(new Call("Billing dispute", 3));
calls.offer(new Call("Account locked", 5));
calls.offer(new Call("Password reset", 2));
calls.offer(new Call("Cannot access email", 4));
calls.offer(new Call("Refund request", 3));
calls.offer(new Call("Service outage", 5));
calls.offer(new Call("Update payment method", 1));
calls.offer(new Call("Incorrect invoice", 3));
calls.offer(new Call("Connection dropping", 4));

calls.offer(new Call("New account setup", 2));
calls.offer(new Call("Cancel subscription", 2));
calls.offer(new Call("Security concern", 5));
calls.offer(new Call("Slow internet speed", 4));
calls.offer(new Call("Change account details", 1));
calls.offer(new Call("Unexpected charge", 4));
calls.offer(new Call("Device not connecting", 3));
calls.offer(new Call("Request technical support", 3));
calls.offer(new Call("Website unavailable", 5));
calls.offer(new Call("Reset voicemail", 1));

calls.offer(new Call("Lost account access", 5));
calls.offer(new Call("Payment failed", 4));
calls.offer(new Call("Request service upgrade", 2));
calls.offer(new Call("Incorrect billing address", 1));
calls.offer(new Call("Report suspicious activity", 5));
calls.offer(new Call("Printer connection issue", 2));
calls.offer(new Call("Software installation help", 3));
calls.offer(new Call("Cancel appointment", 1));
calls.offer(new Call("Mobile app crashing", 4));
calls.offer(new Call("Request account information", 2));

calls.offer(new Call("Emergency service interruption", 5));
calls.offer(new Call("Subscription renewal issue", 3));
calls.offer(new Call("Forgot username", 1));
calls.offer(new Call("Unable to make payment", 4));
calls.offer(new Call("Network security issue", 5));
calls.offer(new Call("Request product information", 1));
calls.offer(new Call("Phone line disconnected", 4));
calls.offer(new Call("Incorrect password", 2));
calls.offer(new Call("Data not loading", 3));
calls.offer(new Call("Request a callback", 1));

calls.offer(new Call("Major connection failure", 5));
calls.offer(new Call("Change subscription plan", 2));
calls.offer(new Call("Duplicate payment", 4));
calls.offer(new Call("Email delivery failure", 3));
calls.offer(new Call("Report service outage", 5));
calls.offer(new Call("Update contact number", 1));
calls.offer(new Call("Slow application performance", 3));
calls.offer(new Call("Account verification issue", 4));
calls.offer(new Call("Request account deletion", 2));
calls.offer(new Call("Router malfunction", 4));

calls.offer(new Call("Unauthorized account access", 5));
calls.offer(new Call("Question about charges", 2));
calls.offer(new Call("Request technical consultation", 2));
calls.offer(new Call("Unable to download files", 3));
calls.offer(new Call("Service completely unavailable", 5));
calls.offer(new Call("Change billing cycle", 1));
calls.offer(new Call("Mobile network problems", 4));
calls.offer(new Call("Request password change", 1));
calls.offer(new Call("Application login failure", 4));
calls.offer(new Call("Incorrect account balance", 3));

calls.offer(new Call("Critical system error", 5));
calls.offer(new Call("Request service cancellation", 2));
calls.offer(new Call("Payment confirmation missing", 3));
calls.offer(new Call("Cannot receive messages", 3));
calls.offer(new Call("Report compromised account", 5));
calls.offer(new Call("Update personal information", 1));
calls.offer(new Call("Hardware replacement request", 3));
calls.offer(new Call("Internet intermittently disconnects", 4));
calls.offer(new Call("Request billing explanation", 2));
calls.offer(new Call("Unable to activate service", 4));

calls.offer(new Call("Complete network failure", 5));
calls.offer(new Call("Request account upgrade", 2));
calls.offer(new Call("Refund not received", 4));
calls.offer(new Call("Email password issue", 2));
calls.offer(new Call("Suspicious payment activity", 5));
calls.offer(new Call("Change notification settings", 1));
calls.offer(new Call("Technical support follow-up", 3));
calls.offer(new Call("Application freezes frequently", 4));
calls.offer(new Call("Request service information", 1));
calls.offer(new Call("Incorrect subscription charge", 3));

calls.offer(new Call("Server connection failure", 5));
calls.offer(new Call("Update payment information", 1));
calls.offer(new Call("Unable to access website", 4));
calls.offer(new Call("Request account recovery", 4));
calls.offer(new Call("Report possible fraud", 5));
calls.offer(new Call("Change email address", 1));
calls.offer(new Call("Device setup assistance", 2));
calls.offer(new Call("Delayed service activation", 3));
calls.offer(new Call("Request invoice copy", 1));
calls.offer(new Call("Repeated connection failures", 4));

calls.offer(new Call("System-wide service disruption", 5));
calls.offer(new Call("Incorrect service plan", 2));
calls.offer(new Call("Payment processing error", 4));
calls.offer(new Call("Request technical assistance", 3));
calls.offer(new Call("Account security breach", 5));
calls.offer(new Call("Update mailing address", 1));
calls.offer(new Call("Application compatibility issue", 3));
calls.offer(new Call("Cancel recurring payment", 2));
calls.offer(new Call("Unable to connect to network", 4));
calls.offer(new Call("General service question", 1));
		
		Scanner input = new Scanner(System.in);
		
		System.out.println("Welcome to the Call Center! Please choose one of two options below:");
		System.out.println("1. Submit a call request");
		System.out.println("2. Address a call request");
		int response = input.nextInt();
		
		if(response == 1) {
			System.out.println("Please type in the details of your request: ");
			String details = input.next();
			System.out.println("Please enter the urgency of your request on a scale from 1 to 5");
			
			while(!input.hasNextInt()) {
				System.out.println("Please enter a valid response");
				input.next();
			}
			
			int urgency = input.nextInt();
			
			Call userRequest = new Call(details, urgency);
			calls.offer(userRequest);
			System.out.println("Your call " + userRequest + " has been added! You are number " + getIndex(calls, userRequest) + " in line!");
			
		}
		
		if(response == 2) {
			Call toAddress = calls.peek();
			System.out.println("The highest priority call as of right now is " + toAddress + ". Would you like to address this issue? ");
			boolean address = input.nextBoolean();
			if(address) {
				calls.remove();
				System.out.println("You've addressed " + toAddress + "!");
			} else {
				System.out.println("You haven't addressed any calls.");
			}
			System.out.println("There are now " + calls.size() + " calls left.");
		}
		
		
	}
	
	public static int getIndex(PriorityQueue queue, Call call) {
		PriorityQueue copy = new PriorityQueue(queue);
		int rank = 1;
		while (!copy.isEmpty()) {
		    if (copy.poll().equals(call)) {
		        break;
		    }
		    rank++;
		}
		return rank;
	}

}
