package task3;


public class Task3 {
    
   public static void main(String[] args) {
        subtask3 arrayMethod = new subtask3(5);

        arrayMethod.insert(10);
        arrayMethod.insert(20);
        arrayMethod.insert(30);
        arrayMethod.printArray();
        arrayMethod.remove(5);
        arrayMethod.printArray();
        
    }
}
