// Represents the hh:mm time format using an AM/PM format. 
public class TimeFormat {
	public static void main(String[] args) {
		String time = args[0];
		String[] arr = time.split(":");

		int hoursNum = Integer.parseInt(arr[0]);
		int minutesNum = Integer.parseInt(arr[1]);

		String minutesStr;
		if (minutesNum < 10) {
			minutesStr = "0" + minutesNum;
		} else {
			minutesStr = "" + minutesNum;
		}

		String period;
		int displayHour;

		if (hoursNum == 0) {
			displayHour = 0;
			period = "AM";
		} else if (hoursNum < 12) {
			displayHour = hoursNum;
			period = "AM";
		} else if (hoursNum == 12) {
			displayHour = 12;
			period = "PM";
		} else {
			displayHour = hoursNum - 12;
			period = "PM";
		}

		System.out.println(displayHour + ":" + minutesStr + " " + period);
	}
}