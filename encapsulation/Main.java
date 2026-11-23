package encapsulation;

public class Main {
	public static void main(String[] args) {
		Recharge r = new Recharge("9381880495","jio",12);
		System.out.println(r.getMobileNum());
		System.out.println(r.getOpName());
		System.out.println(r.getAmo());
	}
}
