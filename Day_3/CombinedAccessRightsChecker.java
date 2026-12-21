package Day_3;
/*
10. Combined Access Rights Checker (View, Edit, Delete)
Scenario
At ArchiveVault, compact numeric permission masks encode three rights inside one single number: 1 = View, 2 = Edit, and 4 = Delete. For example, permission code 5 combines View (1) and Delete (4).
Test permission code 5 against each right independently using paired number-flag checks and print Yes/No beside each right.
1. Flag Weights: View = 1, Edit = 2, Delete = 4.
2. Separate Checks: Report Yes or No for View, Edit, and Delete independently.
Problem Requirement
Decode numeric permission flags (1=View, 2=Edit, 4=Delete) using paired number-flag checks.
Sample Input


Permission Code: 5
Sample Output


Code 5 -> View: Yes | Edit: No | Delete: Yes

 */

import java.util.Scanner;

public class CombinedAccessRightsChecker {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Get the permission code
        System.out.print("Permission Code: ");
        int code = sc.nextInt();

        System.out.print("Code " + code + " -> ");

        // Check if the user can view the file
        if ((code & 1) == 1) {
            System.out.print("View: Yes | ");
        }
        else {
            System.out.print("View: No | ");
        }

        // Check if the user can edit the file
        if ((code & 2) == 2) {
            System.out.print("Edit: Yes | ");
        }
        else {
            System.out.print("Edit: No | ");
        }

        // Check if the user can delete the file
        if ((code & 4) == 4) {
            System.out.println("Delete: Yes");
        }
        else {
            System.out.println("Delete: No");
        }

        sc.close();
    }
}