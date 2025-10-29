// Splits a restaurant bill evenly among three diners.
public class Bill3 {
	public static void main(String[] args) {
		String n1, n2, n3;
		double sum;
		n1 = args[0];
		n2 = args[1];
		n3 = args[2];
		sum = Math.ceil((Double.parseDouble(args[3]) / 3));
		System.out.println("Dear " + n3 + ", " + n2 + ", " + "and " + n1 + ": " + "pay " + sum + " Shekels each.");
	}
}
