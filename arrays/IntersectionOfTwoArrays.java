package arrays;

import java.util.*;
class IntersectionOfTwoArrays {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> set = new HashSet<>();
        for(int num : nums1) {
            set.add(num);
        }

        Set<Integer> resSet = new HashSet<>();
        for(int num : nums2) {
            if(set.contains(num)) resSet.add(num);
        }

        int[] arr = new int[resSet.size()];
        int k=0;
        for(int ele:resSet){
            arr[k++] = ele;
        }
        return arr;
    }

    public static void main(String[] args) {
        IntersectionOfTwoArrays obj = new IntersectionOfTwoArrays();
        int[] a = {3,4,6,2,2,1,5,3,2};
        int[] b = {3,6,2,7,8};

        int[] anb = obj.intersection(a, b);
        for(int num : anb) {
            System.out.print(num+" ");
        }
    }
}