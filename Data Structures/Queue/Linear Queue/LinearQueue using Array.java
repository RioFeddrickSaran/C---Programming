import java.util.*;
public class Main{
    static class LinearQueue{
        int size;
        int[] queue;
        int front;
        int rear;
        LinearQueue(int n){
            size=n;
            queue=new int[size];
            front=-1;
            rear=-1;}
    void enqueue(int val){
        if(rear==size-1){
            System.out.println("Queue Overflow");
            return;}
        if(front==-1) front=0;
        queue[++rear]=val;
        System.out.println(val+" is Inserted");}
    void dequeue(){
        if(front==-1||front>rear){
            System.out.println("Queue Underflow");
            return;}
            System.out.println("Deleted: " +queue[front]);
            if(front==rear){
                front=-1;
                rear=-1;}
            else front++;}
    void peek(){
        if(front==-1){
            System.out.println("Queue Underflow");
            return;}
        System.out.println(queue[front]);}
    void display(){
        if(front==-1){
            System.out.println("Queue Underflow");
            return;}
        for(int i=front;i<=rear;i++){
            System.out.print(queue[i]+" ");}}
        
    Boolean isEmpty(){
        return front==-1;}
    
    Boolean isFull(){
        return rear==size-1;}}
    
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter queue size: ");
        int n=sc.nextInt();
        LinearQueue q=new LinearQueue(n);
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
