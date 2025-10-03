package task2;

public class subtask2 {
 
 private int[] arr ;
    private int count ;
    
    public subtask2(int index){
        arr = new int[index];
    }

    public void insert(int value){
        arr[count++ ] = value;
    }
    
    
    public void remove(int data){
        int i ;
        for ( i = 0; i < count; i++) {
            if (arr[i] == data) {
               break; 
            }
            
            
        }
        
        if ( i  == count) {
            System.out.println("NOt FOund");
            return;
        }
        
        for (int j = i; j < count-1; j++) {
            arr[j] = arr[j + 1];
        }
        
        count--;
    }

    public void printArray(){
        for (int i = 0; i < count; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println("");
    }


}
