
import java.util.Scanner;

public class LinearSearch {
    public static int Linear(int number[], int key){
        Scanner sc = new Scanner(System.in);

        int count = 0;
        int idx;
        for(int i = 0; i<number.length; i++){
            if(number[i]==key){
                count = count+1;
                idx = i;
                System.out.print(idx+" ");
            }
        }
        System.out.println();
        System.out.println("count : "+count);
        return -1;

    }
    public static void main(String[] args) {
        int number[] = {3,8,1,3,2,4,7,6,4,3};
        int key = 3;
        int index = Linear(number, key);
        
        //System.out.println("print index of arr : "+ Linear(number,key));
        if(index==-1){
            System.out.println("element not found");
        }
        else{
            System.out.println(" element index found : "+index);
        }
    }
}
