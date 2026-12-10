class Node;
{
    int data;
    Node next;
    Node(int data)
{
this.data=data;
this.next=null;
}
}
public class lin {
    public static void main[String[] args]{
        Node head=new Node(6);
        Node fri=new Node(8);
        Node tri=new Node(8);
        head.next=fri;
        fri.next=tri;
        Node temp = head;
        int sum = 0;
        while(temp!=null){
            sum+=temp.data;
            temp=temp.near;
        }
        System.out.println(sum);

    }

    
}
