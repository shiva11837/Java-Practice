package inheritence;

class Payment1 {
	void processpayment(double amount) {
		System.out.println("processing payment"+ (int) amount );
		}
}
class upipayment extends Payment1{
	@Override
	void processpayment(double amount) {
		System.out.println("processing upi payment"+ (int) amount);
	}
}
class creditcardpayment extends Payment1{
	@Override
	void processpayment(double amount) {
		System.out.println("processing credit card payment"+ (int) amount);
	}
}
class netbankingpayment extends Payment1{
	@Override
	void processpayment(double amount) {
		System.out.println("processing net banking payment"+ (int) amount);
	}
}
public class Payment{
	public static void main(String[] args) {
		Payment1 P1;
        P1 = new upipayment();
		P1.processpayment(5000);
		P1 = new creditcardpayment();
		P1.processpayment(5000);
		P1 = new netbankingpayment();
		P1.processpayment(5000);
	}
}
