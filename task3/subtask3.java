package task3;

public class subtask3 {

    private int[] arr;
    private int count;

    public subtask3(int index) {
        arr = new int[index];
    }

    public void insert(int value) {
        arr[count++] = value;
    }

    public void remove(int index) {
        if (index < 0 || index >= count) {
            System.out.println("Invalid Index");
            return;
        }
        for (int j = index; j < count - 1; j++) {
            arr[j] = arr[j + 1];
        }
        count--;
    }

    public void update(int index, int value) {
        if (index < 0 || index >= count) {
            System.out.println("Invalid Index");
            return;
        }
        arr[index] = value;
    }

    public void printArray() {
        for (int i = 0; i < count; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println("");
    }

}
