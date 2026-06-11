public class Common_ele {
    public static void main(String[] args) {
        int[] arr1={5,3,4,6};
        int[] arr2={3,2,0,1};
        for(int i=0;i<arr1.length;i++) {
            for(int j=0;j<arr2.length;j++) {
                if(arr1[i]==arr2[j]) {
                    System.out.print(arr1[i]);
                }
            }
        }
    }
}
