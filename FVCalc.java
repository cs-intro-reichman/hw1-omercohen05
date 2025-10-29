// Computes the future value of a saving investment.
public class FVCalc {
	public static void main(String[] args) {
		double futureValue, rate;
		int currentValue, years;

		currentValue = Integer.parseInt(args[0]);
		rate = Double.parseDouble(args[1]);
		years = Integer.parseInt(args[2]);

		// חישוב נכון של ערך עתידי
		futureValue = currentValue * Math.pow(1 + (rate / 100.0), years);

		System.out.println("After " + years + " years, " + "$" + currentValue +
				" saved at " + rate + "% will yield " + "$" + (int) futureValue);
	}
}