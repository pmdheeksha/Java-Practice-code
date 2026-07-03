public class Examplepro {
    
    //    static void addition(int a,int b){
    //     int sum=a+b;
    //     System.out.println("The sum is: "+sum);
    //    }
    //    static void addition(double a,double b){
    //     double sum=a+b;
    //     System.out.println("The sum is: "+sum);
    //     }
    //     public static void main(String[] args) {
    //         int value1=10;
    //         int value2=20;
    //         double value3=10.5;
    //         double value4=20.5;
    //         addition(value1,value2);
    //         addition(value3,value4);
    //     }


    static void addition(int a,int b){
        int sum=a+b;
        System.out.println("The sum is: "+sum);
       }
    static void addition(int a,int b,int c){
        int sum=a+b+c;
        System.out.println("The sum is: "+sum);
        }
        public static void main(String[] args) {
            int value1=10;
            int value2=20;
            int value3=30;
            addition(value1,value2);
            addition(value1,value2,value3);
        }
    }
