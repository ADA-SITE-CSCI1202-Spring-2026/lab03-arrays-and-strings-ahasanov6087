package Week04;
import java.util.Scanner;
public class Assigment02 {
    public static int minFind(int[] array){
        int min=array[0];
        for (int i=0;i<array.length;i++){
            if(min>array[i]){
                min=array[i];
            }
        }
        return min;
    }
    public static int maxFind(int[] array) {
        int max=array[0];
        for (int i = 0; i < array.length; i++) {
            if (max < array[i]) {
                max = array[i];
            }
        }
        return max;
    }
    // Command line
//    public static void main(String[] args) {
//        int[] array = new int[args.length];
//        for(int i=0;i<args.length;i++){
//            array[i] = Integer.parseInt(args[i]);
//        }
//        System.out.println("Minimum is "+minFind(array));
//        System.out.println("Maximum is "+maxFind(array));
//    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        int[] array = new int[n];
        for(int i=0; i<n;i++){
            int m = scanner.nextInt();
            array[i]=m;
        }
        System.out.println("Minimum is "+minFind(array));
        System.out.println("Maximum is "+maxFind(array));
    }
}
