public class proirity {
    static Node front=null;
    static Node rear=null;
    static class Node{
        Node prev,next;
        int pr,data;
        Node(int p,int d){
            pr=p;
            data=d;
            this.prev=prev;
            this.next=next;
        }
    }
    static void push(int data,int p){
        Node n=new Node(p,data);
        if(front==null){
            front=rear=n;
        }
        else if(front.pr>p){
            n.next=front;
            front.prev=n;
            front=n;
        }
        else if(rear.pr<=p){
            n.prev=rear;
            rear.next=n;
            rear=n;
        }
        else{
            Node temp=front;
            while(temp!=null && temp.pr<=p){
                temp=temp.next;
            }
            n.next=temp;
            n.prev=temp.prev;
            temp.prev.next=n;
            temp.prev=n;
        }
    }
    static void display(){
        Node temp=front;
        while(temp!=null){
            System.out.println(temp.data+" : "+temp.pr);
            temp=temp.next;
        }
    }
    static void pop(){
        if(front==null){
            System.out.println("queue is empty");
        }
        else{
        System.out.println(front.data);
        front=front.next;
        if(front==null){
            front=rear;
        }
        else{
            front.prev=null;
        }
        }
    }
    static void peek(){
        System.out.println(front.data+":"+front.pr);
    }
    public static void main(String args[]){
        push(101,2);
        push(109,4);
        push(103,1);
        push(106,8);
        push(107,5);
        display();
        pop();
        display();
        peek();
    }
}
