package IBHLQueues;

import java.util.PriorityQueue;
import java.util.Scanner;

public class CallCenter {

	public static void main(String[] args) {
		PriorityQueue<Call> calls = new PriorityQueue<Call>();
		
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
			System.out.println("The highest priority call as of right now is " + toAddress);
			boolean address = input.nextBoolean();
			if(address) {
				calls.remove();
				System.out.println("You've addressed " + toAddress + "!");
			} else {
				System.out.println("You haven't addressed any calls.");
			}
			System.out.println("There are now " + calls.size() + "calls left.");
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
