package com.chitkara;

import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
//        List<Integer> list = new ArrayList<>();
//        list.add(1);
//        list.add(2);
//        list.add(3);
//        list.add(4);
//        System.out.println(list);
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr = new int[n];
        int m=0;
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            m=Math.max(m,arr[i]);
        }
        int[] arr1 = new int[m+1];
        for(int i=0;i<n;i++){
            arr1[arr[i]]=1;
        }
        int l=0;
        for(int i=0;i<=m;i++){
            if(arr1[i]==1){
                arr[l]=i;
                l++;
            }
        }
//        for(int i:arr){
//            System.out.println(i);
//        }
//        Arrays.sort(arr);
        int max=0;
        int i=0;
        int j=n-1;
        for(int k=0;k<n/2;k++) {
            max = Math.max(max, arr[i] ^ arr[j]);
            i++;
            j--;
        }
        System.out.print(max);
    }
}