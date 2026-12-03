import java.util.*;
public class Main{
    static class CircularQueue{
        int size;
        int[] queue;
        int front;
        int rear;
        CircularQueue(int n){
            size=n;
            queue=new int[size];
            front=-1;
            rear=-1;}
        void enqueue(int val){
            if((rear+1)%size==front){
                System.out.println("Queue Overflow");
                return;}
            if(front==-1) front=0;
            rear=(rear+1)%size;
            System.out.println(val+" is Inserted");
            queue[rear]=val;}
        void dequeue(){
            if(front==-1){
                System.out.println("Queue Underflow");
                return;}
            System.out.println(queue[front]+" is Removed");
            if(rear==front){
                front=-1;
                rear=-1;}
            else front=(front+1)%size;}
        void peek(){
            if(front==-1){
                System.out.println("Queue is Empty");
                return;}
            System.out.println(queue[front]);}
        void display(){
            if(front==-1){
                System.out.println("Queue is Empty");
                return;}
            int i=front;
            while(true){
                System.out.print(queue[i]+" ");
                if(i==rear) break;
                i=(i+1)%size;}}
        Boolean isEmpty(){
            return front==-1;}

        Boolean isFull(){
            return (rear+1)%size==front;}}
        
        public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter queue size: ");
        int n=sc.nextInt();
        CircularQueue q=new CircularQueue(n);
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
                    q.enqueue(sc.nextInt());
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
