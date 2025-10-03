/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package task1;

/**
 *
 * @author rajan
 */
public class Task1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
 
        subtask1 newArr = new subtask1(2);
        newArr.add(15);
        newArr.add(25);
        newArr.add(50);
        newArr.add(5);
        newArr.add(300);
        newArr.add(60);
        newArr.add(35);
        newArr.print();
        System.out.println(newArr.indexOf(25) == -1 ? "Not FOund" : "Found At Index " + newArr.indexOf(25));
        newArr.sortArray();
        newArr.print();
        System.out.println( newArr.binarySearch(50) == -1 ? "Not FOund " : "Found At Index " + newArr.binarySearch(50));
       
 
    }

}
