public class basic {
    public static void question(int arr[]){
        for(int i = 0; i<arr.length-1; i++){
            for(int j=i+1; j<arr.length-2; j++){
                if(arr[i]==arr[j]){
                    System.out.println("index : "+i+" " +j);
                }
            }
        }
    }
    public static void main(String[] args) {
        int arr[] = {1,2,3,4,3,4,5,4};
        question(arr);
    }
}
