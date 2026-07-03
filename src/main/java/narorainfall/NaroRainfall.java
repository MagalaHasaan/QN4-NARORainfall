/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package narorainfall;

/**
 *
 * @author HP CORE 5 2025
 */
public class NaroRainfall {

    public static void main(String[] args) {
        System.out.println("Hello World!");
    }
}
import java.util.Random;
public class NaroRainfallMonitor {

public static void main(String[] args) {

// (i) Generates 30 random daily rainfall readings between 0 and 60 mm.

Random random = new Random();

int[] dailyRainfall = new int[30];

int totalRainfall = 0;

int wetDays = 0;

System.out.println("Daily Rainfall Readings (mm):");

for (int i = 0; i < dailyRainfall.length; i++) {

dailyRainfall[i] = random.nextInt(61); // Generates random int from 0 to 60

System.out.print(dailyRainfall[i] + (i < dailyRainfall.length - 1 ? ", " : "\n"));

totalRainfall += dailyRainfall[i];

// (iii) Counts and reports the number of “wet days” (rainfall greater than 30 mm).

if (dailyRainfall[i] > 30) {

wetDays++;

}

}

// (ii) Computes and displays the total and the average monthly rainfall.

double averageRainfall = (double) totalRainfall / dailyRainfall.length;

System.out.println("\n Monthly Summary ");

System.out.println("Total Monthly Rainfall: " + totalRainfall + " mm");

System.out.println("Average Daily Rainfall: " + String.format("%.2f", averageRainfall) + " mm");

System.out.println("Number of Wet Days (> 30 mm): " + wetDays);

// (iv) Uses an if-else-if structure to classify the month as Dry, Normal, or Flood-risk.

System.out.print("Monthly Classification: ");

if (totalRainfall <= 300) {

System.out.println("Dry");

} else if (totalRainfall >= 301 && totalRainfall < 600) {

System.out.println("Normal");

} else { // totalRainfall >= 600

System.out.println("Flood-risk");

}

}

}
