import  java.util.*;
public class sort {
    public static void main(String[] args) {
        int[] arr1={4,5,6};
        int[] arr2={1,2,3};
        int[] arr=new int[arr1.length+arr2.length];
        
        // for(int i=0;i<arr1.length;i++){
        //     arr[k++]=arr1[i];
        // }
        // for(int i=0;i<arr2.length;i++){
        //     arr[k++]=arr2[i];
        // }
        // Arrays.sort(arr);
        // for(int i=0;i<arr.length;i++)
        // System.out.println(arr[i]);
        int i=0;int j=0;
        int k=0;
        while(i<arr1.length && j<arr2.length){
            if(arr1[i]<arr2[j]){
                arr[k++]=arr1[i++];
            }
            else{
                arr[k++]=arr2[j++];
            }

        }
        while(i<arr1.length){
            arr[k++]=arr1[i++];
        }
        while(j<arr2.length){
            arr[k++]=arr2[j++];
        }
        for(int v=0;v<arr.length;v++)
         System.out.println(arr[v]);
    }
}
