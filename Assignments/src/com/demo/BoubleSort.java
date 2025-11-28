package com.demo;

public class BoubleSort {

    public static void main (String[] args){
        int [] a ={ 32, 89,43, 23, 12, 87, 33};
        for(int i=0; i<a.length-1; i++){
            for(int j=0; j<a.length-1; j++){
                if(a[j] > a[j+1]){
              int temp=0;
              temp = a[j];
              a[j] = a[j+1];
              a[j+1] = temp;
                }
            }
           }
        for(int x : a){
            System.out.println(x);
        }
    }
}
