/*9. Smart Thermostat Seasonal Energy Mode Selector
Scenario
At GreenTower Offices, the facility panel selects an air-conditioning mode from season ('S' Summer, 'W' Winter) and current room temperature in Celsius. In Summer: >28 C triggers 'High Cool', 23-28 C triggers 'Eco Cool', <23 C triggers 'Fan Only'. In Winter: <16 C triggers 'High Heat', 16-22 C triggers 'Eco Heat', >22 C triggers 'Fan Only'.
Determine the active mode for Summer at 26 C and display recommended target temperature.
1. Season Choice: Branch cleanly on 'S' vs 'W'.
2. Temp Thresholds: Apply matching cooling/heating bands and display active mode.
Problem Requirement
Select the thermostat operating mode from season letter and indoor temperature.
Sample Input


Season: 'S' (Summer) | Room Temp: 26 C
Sample Output


Season: Summer | Temp: 26 C -> Mode: Eco Cool
*/

package Day_3;

import java.util.Scanner;

public class AcTemp {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Ask the user for the season
        System.out.print("Enter season (S/W): ");
        char season = sc.next().charAt(0);

        // Get the current room temperature
        System.out.print("Enter room temperature: ");
        int temp = sc.nextInt();

        // If it is summer
        if (season == 'S') {

            System.out.print("Season: Summer | Temp: " + temp + " C -> ");

            // If the room is too hot
            if (temp > 28) {
                System.out.println("Mode: High Cool");
            }
            // If temperature is between 23 and 28
            else if (temp >= 23) {
                System.out.println("Mode: Eco Cool");
            }
            // No cooling needed
            else {
                System.out.println("Mode: Fan Only");
            }

            System.out.println("Recommended temperature: 24 C");
        }

        // If it is winter
        else if (season == 'W') {

            System.out.print("Season: Winter | Temp: " + temp + " C -> ");

            // If the room is too cold
            if (temp < 16) {
                System.out.println("Mode: High Heat");
            }
            // If temperature is between 16 and 22
            else if (temp <= 22) {
                System.out.println("Mode: Eco Heat");
            }
            // No heating needed
            else {
                System.out.println("Mode: Fan Only");
            }

            System.out.println("Recommended temperature: 20 C");
        }

        // If the user enters something other than S or W
        else {
            System.out.println("Invalid season");
        }

        sc.close();
    }
}