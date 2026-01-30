package Arrays;

public class XORSoltion {
    public static void main(String[] arg){
        int[] input = {2,3,4,2,3};
        System.out.print(findUnique(input));
    }

    public static int findUnique(int[] arr){
        int ans=0;

        for(int i=0; i<arr.length;i++){
            ans = ans ^ arr[i];
        }
        return ans;
    }
}
