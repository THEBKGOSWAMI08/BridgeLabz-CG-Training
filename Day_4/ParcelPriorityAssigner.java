/*
Scenario
Before morning dispatch, supervisor Rakesh computes a simple numeric priority rating: fragile adds +40 points, perishable adds +50 points, express adds +30 points, and distance over 200 km adds +20 points. Ratings >= 80 label 'Tier-1 Urgent', 40-79 label 'Tier-2 Fast', and <40 label 'Tier-3 Standard'.
Evaluate a fragile, express, 250 km parcel (non-perishable) and print its score and label.
1. Additive Points: Fragile (+40), Perishable (+50), Express (+30), Distance > 200 km (+20).
2. Tiers: >=80 Urgent, >=40 Fast, <40 Standard.
Problem Requirement
Sum conditional priority points for a shipment and assign its urgency tier.
Sample Input


Fragile: Yes | Perishable: No | Express: Yes | Distance: 250 km
Sample Output



Priority Score: 90 | Tier: Tier-1 Urgent
*/

package Day_4;

import java.util.Scanner;

public class ParcelPriorityAssigner {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String fragile = sc.next();
        String perishable = sc.next();
        String express = sc.next();
        double distance = sc.nextDouble();

        int score = 0;

        if (fragile.equalsIgnoreCase("Yes")) {
            score = score + 40;
        }
        if (perishable.equalsIgnoreCase("Yes")) {
            score = score + 50;
        }
        if (express.equalsIgnoreCase("Yes")) {
            score = score + 30;
        }
        if (distance > 200) {
            score = score + 20;
        }

        String tier = "";
        if (score >= 80) {
            tier = "Tier-1 Urgent";
        } else if (score >= 40) {
            tier = "Tier-2 Fast";
        } else {
            tier = "Tier-3 Standard";
        }

        System.out.println("Priority Score: " + score + " | Tier: " + tier);

        sc.close();
    }
}