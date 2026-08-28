/**
 * Insert Delete GetRandom O(1)
 *
 * Design a data structure that supports insert, remove and getRandom, all in
 * average O(1) time. getRandom must return each contained element with equal
 * probability.
 *
 * 思路：ArrayList + HashMap 组合。
 *   - ArrayList 提供 O(1) 的随机下标访问，getRandom 只需要随机一个下标。
 *   - HashMap<value, index> 让 remove 能 O(1) 定位元素。
 * 删除的关键技巧：不要在中间删（那是 O(n)），
 * 而是把最后一个元素搬到被删元素的位置上，再删掉末尾，并同步更新 map 里的下标。
 *
 * Time  O(1) average for all three operations.
 * Space O(n)
 */
public class RandomizedSet {
    private final List<Integer> values = new ArrayList<>();
    private final Map<Integer, Integer> valueToIndex = new HashMap<>();
    private final Random random = new Random();

    public boolean insert(int val) {
        if (valueToIndex.containsKey(val)) {
            return false;
        }
        valueToIndex.put(val, values.size());
        values.add(val);
        return true;
    }

    public boolean remove(int val) {
        Integer indexToRemove = valueToIndex.get(val);
        if (indexToRemove == null) {
            return false;
        }

        int lastIndex = values.size() - 1;
        int lastValue = values.get(lastIndex);

        // Move the tail element into the hole so the removal stays O(1).
        values.set(indexToRemove, lastValue);
        valueToIndex.put(lastValue, indexToRemove);

        values.remove(lastIndex);
        valueToIndex.remove(val);
        return true;
    }

    public int getRandom() {
        return values.get(random.nextInt(values.size()));
    }
}
