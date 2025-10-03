

class Task4 {
    
    public static void main(String[] args) {
        subtask4 arrayList = new subtask4();
        System.out.println("20 random integers stored in ArrayList:");
        System.out.println(arrayList.getList());

        arrayList.sortList();
        System.out.println("Sorted ArrayList:");
        System.out.println(arrayList.getList());

        int key = 56; 
        int index = arrayList.binarySearch(key);
        if (index >= 0) {
            System.out.println("Element " + key + " found at index: " + index);
        } else {
            System.out.println("Element " + key + " not found in the list.");
        }
    }
}