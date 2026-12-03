package IBHLQueues;

public class Call implements Comparable<Call>{
	
	public String details;
	public int urgency;
	
	public Call(String details, int urgency) {
		this.details = details;
		this.urgency = urgency;
		
		if(urgency > 5) {
			this.urgency = 5;
		}
	}
	
	public int compareTo(Call otherCall) {
		return this.urgency - otherCall.urgency;
	}
	
	public String toString() {
		return this.details + ", urgency of " + this.urgency;
	}

}
