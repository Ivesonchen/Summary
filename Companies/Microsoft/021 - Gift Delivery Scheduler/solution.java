import java.util.*;
import java.math.*;

class Employee {
    int start;
    int end;
    int id; // Unique identifier for the employee/delivery

    Employee(int s, int e, int i) {
        start = s;
        end = e;
        id = i;
    }
}

class Solution {
    public int giftDeliveryScheduler(int[][] intervals, int n) {
        int total = intervals.length;
        boolean[] delivered = new boolean[total];  // Mark which delivery has been completed.
        int finished = 0;
        int finishingHour = 9; // Record the hour when the last delivery finished (actual finish is hour + 1)
        Employee[] employees = new Employee[total];

        // Create Employee objects from the intervals.
        for (int i = 0; i < total; i++) {
            employees[i] = new Employee(intervals[i][0], intervals[i][1], i);
        }

        int day = 1;
        // Simulate day-by-day scheduling until all deliveries are finished
        while (finished < total) {
            for (int hour = 9; hour < 17 && finished < total; hour++) {
                // For the current hour, select orders that are not yet delivered and within their available window.
                // Create a priority queue to process orders by earliest available end time.
                PriorityQueue<Employee> available = new PriorityQueue<>(Comparator.comparingInt(e -> e.end));
                for (Employee emp : employees) {
                    if (!delivered[emp.id] && emp.start <= hour && hour < emp.end) {
                        available.offer(emp);
                    }
                }

                // Process up to n deliveries in the current hour.
                int capacity = n;
                int deliveredThisHour = 0;
                while (!available.isEmpty() && capacity > 0) {
                    Employee emp = available.poll();
                    delivered[emp.id] = true;  // Mark this order as delivered
                    finished++;
                    capacity--;
                    deliveredThisHour++;
                }

                // Update the finishing hour if any deliveries occurred this hour.
                if (deliveredThisHour > 0) {
                    finishingHour = hour + 1;
                }
            }
            // If not all deliveries are done, move to the next day.
            if (finished < total) {
                day++;
            }
        }
        return finishingHour;
    }
}
