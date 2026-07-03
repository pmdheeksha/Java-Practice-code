public class Deletion {
    public static void main(String[] args){
        int[]arr={10,25,20,30,50};
        int position=2;
        for(int i=position;i<arr.length-1;i++){
            arr[i]=arr[i+1];
        }       
        for(int i=0;i<arr.length-1;i++){
            System.out.print(arr[i]+" ");
        }   
}
