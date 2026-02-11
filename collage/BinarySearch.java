public class BinarySearch {
    public static int Binary(int number[], int key){
        int start = 0; 
        int end = number.length-1;
        while(start<end){
             int mid = (start+end)/2;
            if(number[mid]==key){
                return mid;
            }
            else if(number[mid]<key){
                start = mid+1;
            }
            else{
                end = mid-1;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int number[] = {3,5,9,12,18,20,22,28,32,38,40};
        int key = 9;
        System.out.println(Binary(number, key));
        
    }
}
