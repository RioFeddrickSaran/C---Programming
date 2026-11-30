import java.util.*;
public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int max=1;
        int[] arr=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();}
        for(int i=0;i<(1<<n);i++){
            int count=0;
            int prev=0;
            int diff=0;
            ArrayList<Integer> list=new ArrayList<>();
            for(int j=0;j<n;j++){
                if((i&(1<<j))!=0){
                    if(count==0){
                        count=1;
                        prev=arr[j];}
                    else if(count==1){
                        diff=arr[j]-prev;
                        count=2;
                        prev=arr[j];}
                    else if(diff==(arr[j]-prev)){
                        count++;
                        prev=arr[j];}
                    else break;}}
            max=Math.max(max,count);}
        System.out.println("Longest Streak: "+max);}}
