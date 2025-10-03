package task2;


public class Task2 {
    
   public static void main(String[] args) {
        subtask2 arrayMethod = new subtask2(5);

        arrayMethod.insert(10);
        arrayMethod.insert(20);
        arrayMethod.insert(30);
        arrayMethod.printArray();
        arrayMethod.remove(5);
        arrayMethod.printArray();
        
    }
}
