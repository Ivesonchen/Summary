import java.util.*;

class ProductPriceManager {
        private Map<String, Integer> priceByDate;

        public ProductPriceManager(List<String> records) {
            priceByDate = new HashMap<>();
            for (String record : records) {
                String[] parts = record.split(", ");
                String date = parts[1].trim();
                int price = Integer.parseInt(parts[2].trim());
                priceByDate.put(date, price);
            }
        }

        public int getPrice(String date) {
            if (!priceByDate.containsKey(date)) {
                return -1;
            }
            return priceByDate.get(date);
        }

        public String getPercentageChange(String date1, String date2) {
            int price1 = getPrice(date1);
            int price2 = getPrice(date2);

            if (price1 == -1 || price2 == -1 || price1 == 0) {
                return "";
            }

            double price1Double = (double) price1;
            double price2Double = (double) price2;

            double percentChange = ((price2Double - price1Double) / price1Double) * 100.0;

            float roundedChange = (float) (Math.round(percentChange * 100.0) / 100.0);

            // Add 0.0f to handle the negative zero case and format the result
            return String.format("%.2f%%", roundedChange + 0.0f);
        }
    }
