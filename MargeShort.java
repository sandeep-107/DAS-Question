public class MargeShort {
    public static void printArr(int arr[]){
    for(int i = 0; i<arr.length; i++){
        System.out.print(arr[i]+" ");
    }
    System.out.println();
    }
    public static void Margeshort(int arr[], int start, int end){
        while(start>=end){
            return;
        }
        if(start<end){
        int mid = start+(end-start)/2;
        Margeshort(arr, start, mid);//left
        Margeshort(arr, mid+1, end);//right
        Marge(arr, start, mid, end);
        }
    }
    public static void Marge(int arr[],int start, int mid, int end){
        int temp[] = new int[end-start+1];
        int i = start;
        int j = mid+1;
        int k = 0;

        while(i<=mid && j<=end){
            if(arr[i] < arr[j]){
                temp[k] = arr[i];
                i++;
            }
            else{
                temp[k] = arr[j];
                j++;
            }
            k++;
        }
        while(i<=mid){
            temp[k++] = arr[i++];
        }
        while(j<=end){
            temp[k++] = arr[j++];
            }
            for(k=0, i=start; k<temp.length; k++,i++){
                arr[i] = temp[k];
        }
    }
    public static void main(String[] args) {
        int arr[] = {3,5,9,4,6,2,10,14,12};
        Margeshort(arr, 0,arr.length-1);
        printArr(arr);
    }
}
