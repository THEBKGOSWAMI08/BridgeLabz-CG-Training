/*
Station announcer Meera adds a train's travel duration (in minutes) onto its departure time (24-hour HH and MM) to announce the exact arrival clock time and note how many days later it arrives.
Starting at 22:45 with a 195-minute journey, compute exact arrival day offset and HH:MM.
1. Convert to Total Minutes: (hour * 60 + minute) + duration.
2. Wrap Days: Days ahead = total / 1440; remaining minutes split back into HH and MM.
Problem Requirement
Add travel minutes onto a 24-hour departure time and compute arrival time and day rollover.
Sample Input


Departure: 22:45 | Travel Duration: 195 minutes
Sample Output


Arrival Time: 02:00 (+1 day)

*/

package Day_4;

import java.util.Scanner;

public class TrainArrivalCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String time = sc.next().trim();
        int duration = sc.nextInt();

        String[] parts = time.split(":");
        int hour = Integer.parseInt(parts[0]);
        int minute = Integer.parseInt(parts[1]);

        int totalMinutes = (hour * 60 + minute) + duration;
        int daysAhead = totalMinutes / 1440;
        int remainingMinutes = totalMinutes % 1440;

        int arrivalHour = remainingMinutes / 60;
        int arrivalMinute = remainingMinutes % 60;

        String hStr = "";
        if (arrivalHour < 10) {
            hStr = "0" + arrivalHour;
        } else {
            hStr = "" + arrivalHour;
        }

        String mStr = "";
        if (arrivalMinute < 10) {
            mStr = "0" + arrivalMinute;
        } else {
            mStr = "" + arrivalMinute;
        }

        if (daysAhead == 0) {
            System.out.println("Arrival Time: " + hStr + ":" + mStr);
        } else if (daysAhead == 1) {
            System.out.println("Arrival Time: " + hStr + ":" + mStr + " (+1 day)");
        } else {
            System.out.println("Arrival Time: " + hStr + ":" + mStr + " (+" + daysAhead + " days)");
        }

        sc.close();
    }
}