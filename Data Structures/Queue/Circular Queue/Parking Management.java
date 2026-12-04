import java.util.*;
public class Main{
     public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int size=10,front=0,rear=-1;
        ArrayDeque<Integer> q=new  ArrayDeque<>();
        while(true){
            int n=sc.nextInt();
            if(n==1){
                int car=sc.nextInt();
                if(q.size()==size){
                    System.out.println("Parking Slot is Full");}
                else{
                    rear=(rear+1)%size;
                    q.offer(car);
                    System.out.println("Car "+car+" is parked in slot "+rear);}}
            else if(n==2){
                if(q.isEmpty()) System.out.println("Parking slot is empty");
                else{
                    System.out.print("Car "+q.poll()+" is retrieved from the slot "+front);
                    front=(front+1)%size;}}
            else if(n==3) break;
            else System.out.println("Invalid choice");}}}
