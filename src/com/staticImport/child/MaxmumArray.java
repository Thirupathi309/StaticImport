package com.staticImport.child;

public class MaxmumArray {
		public static void main(String[] args) {
			int arr[]= {15,8,9,2,11,4};
			int Max=arr[0];
			for(int i=0;i<arr.length;i++) {
				if(arr[i]>Max) {
					Max=arr[i];
				}}
			System.out.println("Max array:"+Max);
	
}
}



