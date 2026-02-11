// public class array1 {
//     public static void arr(int marks[], int nonChange){
//         nonChange = 10;
//         for(int i = 0 ; i<=marks.length-1; i++){
//             System.out.println(marks[i]+1 + " ");
//         }
//     }
//     public static void main(String[] args) {
//         int marks[] = {95,96,97};
//         int nonChange = 5;
//         System.out.println(nonChange);
//         arr(marks, nonChange);
//     }
// }


public class array1 {
    public static int  arr(int marks[], int nonChange){
        nonChange = 10;
        for(int i = 0 ; i<=marks.length-1; i++){
            System.out.println(marks[i]+1 + " ");
        }
        return nonChange;
    }
    public static void main(String[] args) {
        int marks[] = {95,96,97}; //jab function ko call kiya jata h to nonChange = 10 ki copy banti h na ki print hota h
        int nonChange = 5;
        for(int i = 0; i<=marks.length-1; i++){
            System.out.println(marks[i]+" ");
        }
        nonChange = arr(marks, nonChange);
        System.out.println(nonChange);
    }
}
