import java.util.*;

class Offer {
    public String offerId;
    public int startAt;
    public int endAt;
    public int userMaxRedemptionCount;

    Offer(String offerId, int startAt, int endAt, int userMaxRedemptionCount) {
        this.offerId = offerId;
        this.startAt = startAt;
        this.endAt = endAt;
        this.userMaxRedemptionCount = userMaxRedemptionCount;
    }
}

class Solution {
    public List<List<String>> findRedeemableOffers(List<List<String>> offers, List<List<String>> events, int processingTime) {

        Map<String, Offer> offerById = new HashMap<>();
        List<Offer> offerOrder = new ArrayList<>();

        for (List<String> offerData : offers) {
            Offer offer = parseOffer(offerData);
            offerById.put(offer.offerId, offer);
            offerOrder.add(offer);
        }

        Map<String, Map<String, Integer>> countByUserAndOffer = new HashMap<>();
        Set<String> userOrder = new LinkedHashSet<>();

        for (List<String> event : events) {
            String userId = event.get(0);
            int timestamp = Integer.parseInt(event.get(1));
            String action = event.get(2);
            String offerId = event.get(3);

            userOrder.add(userId);

            if (timestamp > processingTime) {
                continue;
            }

            Offer offer = offerById.get(offerId);
            if (timestamp < offer.startAt || timestamp > offer.endAt) {
                continue;
            }

            Map<String, Integer> countsForUser = countByUserAndOffer.get(userId);
            if (countsForUser == null) {
                countsForUser = new HashMap<>();
                countByUserAndOffer.put(userId, countsForUser);
            }

            int count = countsForUser.getOrDefault(offerId, 0);
            if ("redeem".equals(action)) {
                countsForUser.put(offerId, count + 1);
            } else {
                countsForUser.put(offerId, count - 1);
            }
        }

        List<List<String>> result = new ArrayList<>();

        for (String userId : userOrder) {
            List<String> redeemableOffers = new ArrayList<>();
            redeemableOffers.add(userId);

            Map<String, Integer> countsForUser = countByUserAndOffer.get(userId);

            for (Offer offer : offerOrder) {
                int count = countsForUser == null ? 0 : countsForUser.getOrDefault(offer.offerId, 0);

                if (offer.startAt <= processingTime && processingTime <= offer.endAt
                        && count < offer.userMaxRedemptionCount) {
                    redeemableOffers.add(offer.offerId);
                }
            }

            result.add(redeemableOffers);
        }

        return result;
    }

    private Offer parseOffer(List<String> offerData) {
        return new Offer(offerData.get(0), Integer.parseInt(offerData.get(1)), Integer.parseInt(offerData.get(2)),
                Integer.parseInt(offerData.get(3)));
    }
}
