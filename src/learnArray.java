import java.util.Scanner;


public class learnArray {
    public static void main(String[] args) {
        // lets starts
//        // outline
//        Exceeding Array bounds
//        Printing char arrays
//        OUTLINE
//        Anonymous arrays
//        Passing arrays to methods
//        Returning arrays from methods
        /* ArrayIndexOutOfBoundsException
       char[] chars= {'a','b','c','d','e'};
      //index -1 is out of bounds for length 4
       System.out.println(chars[-1]);// error
        // index 4 is out of bounds of length 4
        System.out.println(chars[4]);// error
        // index 3 is inside of bounds of length 4
        System.out.println(chars[3]);// show character d
        System.out.println(chars);// show abcde
        */
        int numbers[]={0,1};
        change(numbers);//{1,2}
        printArray(numbers);// print those changed number by running the for loops at each index item
        System.out.println();
        System.out.println(getnumber());// print x =1 means 1 print in window and it is destroyed after the method
        printArray(getnumbers());


    }
    public static void change(int[] numbers){
        numbers[0]=1;//{1,1}
        numbers[1]=2; //{1,2}
    }
    public static void printArray(int[] numbers) {
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }
    }
    public static int getnumber(){
        int x=1;
        return x;
    }
     public static int[] getnumbers(){
        return new int[]  {1,2,33,3 };
     }
}
