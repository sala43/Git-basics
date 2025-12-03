package src.main.java.org.example.demo;

import java.util.*;
import java.util.stream.Collectors;

public class Streams {
    public static void main(String[] args) {

        int[] arr3={1,2,3};
        int[] arr2={4,5,6};
        int[] arr1={7,8,9};
int i,j=0,k=0;
        for(i=0;i<arr1.length;i++){
            System.out.println(arr1[i]+" "+arr2[j]+" "+arr3[k]);
            j++;
            k++;
        }
//        for(int i=0;i<arr1.length;i++){
//            for(int j=i;j<arr2.length;j++){
//                for(int k=i;k<arr3.length;k++){
//                    System.out.println(arr1[i]+" "+arr2[j]+" "+arr3[k]);
//                    break;
//                }
//                break;
//            }
//        }

//        String str1="anagram";
//        String str2="nagaram";
//        if(str1.length()==str2.length()){
//             for(int i=0;i<str1.length();i++){
//
//                 for(int j=0;j<str2.length();j++){
//                     if(str1.charAt(i)==str2.charAt(j)){
//                        str2.replaceFirst(Character.toString(str2.charAt(j)),"  ");
//                       // System.out.println(str2);
//                        break;
//                     }
//                 }
//
//             }
//            if(str2.length()==0){
//                System.out.println("Two strings are equal");
//            }else{
//                System.out.println("Two strings are not equal");
//            }
//        }else{
//            System.out.println("Two strings are not equal");
//        }

//        int[] arr={1,2,3,4,5,6,7,8,9,10,11,12,13};
//
//        for(int i=0;i<3;i++){
//            int sum=0;
//           for(int j=i;j< arr.length;j=j+3){
//               if(j>arr.length){
//                   break;
//               }
//               sum+=arr[j];
//           }
//           System.out.println(sum);
//        }

//        int[] arr={0,5,0,0,9,0,1,4};
//        int big=0;
//        for(int i=0;i<arr.length -1;i++){
//
//            int sum=arr[i] + arr[i+1];
//            if(sum>big){
//                big=sum;
//                sum=0;
//            }
//         //   System.out.println("big :"+big);
//        }
//        System.out.println("big :"+big);
//        int[] arr={-2,1,-3,4,-1,2,1,-5,4};
//        int max=0;
//        int min=0;
//
//        for(int i=0;i<arr.length;i++){
//            for(int j=i;j<arr.length;j++){
//
//                    max=arr[i]+arr[j];
//
//
//            }
//            if(max>min){
//                max =max;
//            }else{
//                min=max;
//            }
//        }
//System.out.println(max);

//        int[] arr={2,7,11,15};
//        int target=9;
//        for(int i=0;i<arr.length;i++){
//            for(int j=1;j<arr.length;j++){
//                if(arr[i]+arr[j] == target){
//                    System.out.println("["+i+" "+j+"]");
//                }else{
//                    continue;
//                }
//            }
//        }
//        Scanner sc=new Scanner(System.in);
//        System.out.println("Enter the two numbers :");
//        int x=sc.nextInt();
//        int y=sc.nextInt();
//         int z=x+y;
//        System.out.println("x + y :" + z);

//        Integer[] arr={100,30,30,84,75,67,};
//        List<Integer> list=new LinkedList<>(Arrays.asList(arr));
//        List<Integer> revNumber=list.stream().sorted().collect(Collectors.toList()).reversed();
//
//
//        System.out.println(list);
//        System.out.println(revNumber);

    }
}
