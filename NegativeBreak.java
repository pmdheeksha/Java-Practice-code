public class NegativeBreak {
    public static void main(String[] args) {
        int [] arr={10,20,-30,20,50};
        for(int i=0;i<arr.length;i++){
            if(arr[i]<0){
                break;
            }
            System.out.println(arr[i]);
        }
    }
}    

