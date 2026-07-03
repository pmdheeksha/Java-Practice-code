public class Searching {
    public static void main(String[] args){
        int[]arr={10,25,20,30,50};
        int search=20;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==search){
                System.out.println(i);
            }
        }
    }
    
}
