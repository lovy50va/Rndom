package dsaSolutions;
import java.util.*;

class Solution {
    public int[] sortArray(int[] nums) {
        mergeSort(nums,0,nums.length-1);
        return nums;
    }

    public void mergeSort(int [] arr, int start , int end){
        if(start<end){
            int mid = (start + end ) / 2;
            mergeSort(arr,0,mid);
            mergeSort(arr,mid+1,end);
            mergeArray(arr,start,mid,end);
        }
    }


    public void mergeArray(int []arr , int start , int mid , int end){
        List<Integer> list = new ArrayList<>();
        int i = start , j = mid+1 ; 
        while(i<=mid && j<=end){
            if(arr[i]<arr[j]){
                list.add(arr[i]);
                i++;
            }else{
                list.add(arr[j]);
                j++;
            }
        }

        while(i<=mid){
            list.add(arr[i]);
        }
        while(j<=end){
            list.add(arr[j]);
        }


        for(int k = 0; k<list.size();k++){
            arr[k+start] = list.get(k);
        }
    }
}