import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int max=0; 
        int n=sc.nextInt();
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();}
        for(int i=0;i<(1<<n);i++){
            int prev=Integer.MAX_VALUE,count=0;
            for(int j=0;j<n;j++){
                if((i&(1<<j))!=0){
                    if(prev>arr[j]){
                        count++;
                        prev=arr[j];}
                    else break;}}
            max=Math.max(max,count);}
        System.out.print(max);}}
