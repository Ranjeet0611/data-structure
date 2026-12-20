public class RandomizedSet {
    List<Integer> list;
    Map<Integer,Integer> hmap;
    public RandomizedSet() {
        list = new ArrayList<>();
        hmap = new HashMap<>();
    }

    public boolean insert(int val) {
        if(hmap.containsKey(val)){
            return false;
        }
        hmap.put(val, list.size());
        list.add(val);
        return true;
    }

    public boolean remove(int val) {
        if (!hmap.containsKey(val)) return false;

    int index = hmap.get(val);
    int lastVal = list.get(list.size() - 1);

    list.set(index, lastVal);
    hmap.put(lastVal, index);

    list.remove(list.size() - 1);
    hmap.remove(val);
    return true;
    }

    public int getRandom() {
        return list.get((int)(Math.random() * list.size()));
    }
}