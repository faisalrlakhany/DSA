package task3;


public class Task3 {
    
   public static void main(String[] args) {
        subtask3 arrayMethod = new subtask3(5);

        arrayMethod.insert(20);
        arrayMethod.insert(40);
        arrayMethod.insert(60);
        arrayMethod.insert(10);
        arrayMethod.insert(80);
        arrayMethod.printArray();
        arrayMethod.remove(5);
        arrayMethod.printArray();
        arrayMethod.update(1, 25);
        arrayMethod.printArray();
    }
}
