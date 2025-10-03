/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package task1;

/**
 *
 * @author rajan
 */
public class subtask1 {

    int[] arr;
    int count;

    public subtask1(int index) {
        arr = new int[index];
    }

    public void add(int value) {
        if (count == arr.length) {
            int[] temp = new int[count * 2];
            for (int i = 0; i < count; i++) {
                temp[i] = arr[i];
            }
            arr = temp;
        }
        arr[count++] = value;
    }

    public int indexOf(int target) {

        for (int i = 0; i < count; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;

    }

    public void sortArray() {
        for (int i = 0; i < count; i++) {
            for (int j = 0; j < count - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int t = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = t;

                }
            }
        }
    }

    public int binarySearch(int data) {
        int low = 0;
        int high = count - 1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid] == data) {

                return mid;
            } else if (arr[mid] < data) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    public void print() {
        for (int i = 0; i < count; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println("");
    }

}
