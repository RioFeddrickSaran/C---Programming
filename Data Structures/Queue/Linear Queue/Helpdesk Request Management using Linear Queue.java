import java.util.*;
public class Main{
     public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int size=5;
        int n=sc.nextInt();
        Queue q=new LinkedList<>();
        for(int i=0;i<n;i++){
            int x=sc.nextInt();
            if(q.size()==size){
                System.out.println("Queue Overflow: Request "+x+" cannot be added");}
            else{
                q.offer(x);
                System.out.println("Request "+x+" added");}}
        int m=sc.nextInt();
        for(int i=0;i<m;i++){
            if (q.isEmpty()) System.out.println("Queue Underflow: No pending requests");
            else{
            int x=q.poll();
            System.out.println("Request " + x + " served");}}
        System.out.print("Pending Requests: ");
        if(q.isEmpty()){
            System.out.println("No pending requests");} 
        else{
        while(!q.isEmpty()){
            System.out.print(q.poll()+" ");}}}}
