import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class subtask4 {
    private List<Integer> list;

    public subtask4() {
        list = new ArrayList<>();
        
        list.add(12);
        list.add(45);
        list.add(23);
        list.add(67);
        list.add(34);
        list.add(89);
        list.add(56);
        list.add(78);
        list.add(90);
        list.add(11);
        list.add(22);
        list.add(33);
        list.add(44);
        list.add(55);
        list.add(66);
        list.add(77);
        list.add(88);
        list.add(99);
        list.add(100);
        list.add(1);
    }

    public List<Integer> getList() {
        return list;
    }

    public void sortList() {
        
        for (int i = 0; i < list.size() - 1; i++) {
            for (int j = 0; j < list.size() - i - 1; j++) {
                if (list.get(j) > list.get(j + 1)) {
                    
                    int temp = list.get(j);
                    list.set(j, list.get(j + 1));
                    list.set(j + 1, temp);
                }
            }
        }
    }

    public int binarySearch(int key) {
        return Collections.binarySearch(list, key);
    }
}
