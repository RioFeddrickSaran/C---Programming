import java.util.*;
public class Main{
    static class PriorityQueue{
        int size;
        int[] queue;
        int[] priority;
        int rear;
        PriorityQueue(int n){
            size=n;
            queue=new int[size];
            priority=new int[size];
            rear=-1;}
        void enqueue(int val,int p){
            if(rear==size-1){
                System.out.println("Queue Overflow");
                return;}
            rear++;
            System.out.println(val+" is Inserted");
            queue[rear]=val;
            priority[rear]=p;}

        void dequeue(){
            if(rear==-1){
                System.out.println("Queue Underflow");
                return;}
            int highest=0;
            for(int i=1;i<=rear;i++){
                if(priority[i]<priority[highest]) highest=i;}
            System.out.println(queue[highest]+" is Removed");
            for(int i=highest;i<rear;i++){
                priority[i]=priority[i+1];
                queue[i]=queue[i+1];}
            rear--;}

        void peek(){
            if(rear==-1){
                System.out.println("Queue is Empty");
                return;}
            int highest=0;
            for(int i=1;i<=rear;i++){
                if(priority[i]<priority[highest]) highest=i;}
            System.out.println(queue[highest]);}

        void display(){
            if(rear==-1){
                System.out.println("Queue is Empty");
                return;}
            for(int i=0;i<=rear;i++){
                System.out.print("Element: "+queue[i]+" Priority: "+priority[i]);}}

        Boolean isEmpty(){
            return rear==-1;}

        Boolean isFull(){
            return rear==size-1;}}
        
        public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter queue size: ");
        int n=sc.nextInt();
        PriorityQueue q=new PriorityQueue(n);
        while(true){
            System.out.println("1.Enqueue");
            System.out.println("2.Dequeue");
            System.out.println("3.Peek");
            System.out.println("4.Display");
            System.out.println("5.isEmpty");
            System.out.println("6.isFull");
            System.out.println("7.Exit");
            System.out.print("Enter choice: ");
            int choice=sc.nextInt();
            switch(choice){
                case 1:
                    System.out.print("Enter value: ");
                    int val=sc.nextInt();
                    System.out.print("Enter priority: ");
                    int p=sc.nextInt();
                    q.enqueue(val,p);
                    break;
                case 2:
                    q.dequeue();
                    break;
                case 3:
                    q.peek();
                    break;
                case 4:
                    q.display();
                    break;
                case 5:
                    System.out.println(q.isEmpty());
                    break;
                case 6:
                    System.out.println(q.isFull());
                    break;
                case 7:
                    return;
                default:
                    System.out.println("Invalid Choice");}}}}
