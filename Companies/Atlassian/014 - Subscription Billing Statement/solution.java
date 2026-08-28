import java.util.*;
import java.time.*;

class Event {
    LocalDate date;
    String type; // "START", "SWITCH", "END"
    String plan; // null for END

    Event(LocalDate date, String type, String plan) {
        this.date = date;
        this.type = type;
        this.plan = plan;
    }
}

public class SubscriptionBilling {

    private final Map<String, Integer> priceByPlan;
    private final Map<LocalDate, Event> eventByDate;
    private final int year;
    private final int[] daysInMonth;
    private final long[] monthlySum; // sum of monthly prices over active days per month
    private boolean prepared;

    public SubscriptionBilling(List<List<String>> planPrices, List<List<String>> events) {
        this.priceByPlan = parsePlanPrices(planPrices);
        this.eventByDate = parseEvents(events);
        this.year = extractYear(events);
        this.daysInMonth = computeDaysInMonth(this.year);
        this.monthlySum = new long[12];
        this.prepared = false;
    }

    private Map<String, Integer> parsePlanPrices(List<List<String>> planPrices) {
        Map<String, Integer> prices = new HashMap<>();
        for (List<String> planData : planPrices) {
            String planName = planData.get(0);
            int price = Integer.parseInt(planData.get(1));
            prices.put(planName, price);
        }

        return prices;
    }

    private Map<LocalDate, Event> parseEvents(List<List<String>> events) {
        Map<LocalDate, Event> eventMap = new HashMap<>();
        for (List<String> eventData : events) {
            LocalDate date = LocalDate.parse(eventData.get(0)); // "yyyy-MM-dd"
            String type = eventData.get(1);
            String plan = null;

            if (eventData.size() >= 3) {
                String rawPlan = eventData.get(2);
                if (rawPlan == null || rawPlan.isEmpty()) {
                    plan = null;
                } else {
                    plan = rawPlan;
                }
            }

            eventMap.put(date, new Event(date, type, plan));
        }

        return eventMap;
    }

    private int extractYear(List<List<String>> events) {
        if (events.isEmpty()) {
            return 2024; // default year
        }

        LocalDate firstDate = LocalDate.parse(events.get(0).get(0));
        return firstDate.getYear();
    }

    private int[] computeDaysInMonth(int year) {
        int[] days = new int[12];
        for (int month = 1; month <= 12; month++) {
            days[month - 1] = YearMonth.of(year, month).lengthOfMonth();
        }

        return days;
    }

    // Build per-day contributions into monthlySum exactly once
    private void prepareIfNeeded() {
        if (prepared) {
            return;
        }

        String activePlan = null;

        LocalDate currentDate = LocalDate.of(year, 1, 1);
        LocalDate endDate = LocalDate.of(year, 12, 31);

        while (!currentDate.isAfter(endDate)) {
            // Apply event before billing
            Event event = eventByDate.get(currentDate);
            if (event != null) {
                if ("END".equals(event.type)) {
                    activePlan = null; // not billed today
                } else if ("START".equals(event.type) || "SWITCH".equals(event.type)) {
                    activePlan = event.plan; // billed today with new plan
                }
            }

            if (activePlan != null) {
                Integer monthlyPrice = priceByPlan.get(activePlan);
                if (monthlyPrice != null) {
                    // Add the monthly price to that month's sum for today's active day
                    int monthIndex = currentDate.getMonthValue() - 1;
                    monthlySum[monthIndex] += monthlyPrice;
                }
            }

            currentDate = currentDate.plusDays(1);
        }

        prepared = true;
    }

    public int[] getMonthlyStatement() {
        prepareIfNeeded();
        int[] result = new int[12];
        for (int monthIndex = 0; monthIndex < 12; monthIndex++) {
            int daysInMonth = this.daysInMonth[monthIndex];
            long priceSum = monthlySum[monthIndex]; // sum of monthly prices across active days
            
            // Round half-up
            int rounded = (int) ((priceSum + daysInMonth / 2L) / daysInMonth);
            result[monthIndex] = rounded;
        }

        return result;
    }

    public int getAnnualTotal() {
        int[] monthlyCharges = getMonthlyStatement();
        int total = 0;
        for (int monthlyCharge : monthlyCharges) {
            total += monthlyCharge;
        }
        
        return total;
    }
}
