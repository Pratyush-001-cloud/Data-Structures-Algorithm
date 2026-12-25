

public class mergesortinll {
    public static class Node{
        int data;
        Node next;
        public Node(int data){
            this.data=data;
            this.next=next;
        }
    }
        public static Node head;
        public static Node tail;

        public void addFirst(int data){
            Node newNode=new Node(data);
            if(head==null){
                head=tail=newNode;
                return;
            }
            newNode.next=head;
            head=newNode;
        }
        public void addLast(int data){
            Node newNode=new Node(data);
            if(head==null){
                head=tail=newNode;
                return;
            }
            tail.next=newNode;
            tail=newNode;
        }
        public Node getMid(Node head){
            Node slow=head;
            Node fast=head.next;
            while(fast!=null && fast.next!=null){
                slow=slow.next;//+1
                fast=fast.next.next;//+2
            }
            return slow;
        }
        public Node merge(Node head1,Node head2){
            Node mergedll=new Node(-1);
            Node temp=mergedll;
            while(head1!=null && head2!=null){
                if(head1.data <= head2.data){
                    temp.next=head1;
                    head1=head1.next;
                    temp=temp.next;
                }else{
                    temp.next=head2;
                    head2=head2.next;
                    temp=temp.next;
                }
            }
            while(head1!=null){
                temp.next=head1;
                head1=head1.next;
                temp=temp.next;
            }
            while(head2!=null){
                temp.next=head2;
                head2=head2.next;
                temp=temp.next;
            }
            return mergedll.next;
        }
        public Node mergeSort(Node head){
            if(head==null || head.next==null){
                return head;
            }
            //mid
            Node mid=getMid(head);
            //left and right ms
            Node rightHead=mid.next;
            mid.next=null;
            Node newLeft=mergeSort(head);
            Node newRight=mergeSort(rightHead);
            //merge
            return merge(newLeft,newRight);
        }
        public void print(){
            if(head==null){
                System.out.println("LL is empty");
                return;
            }
            Node temp=head;
            while(temp!=null){
                System.out.print(temp.data+"->");
                temp=temp.next;
            }
            System.out.println("null");
        }
        
        public static void main(String args[]){
            mergesortinll ll=new mergesortinll();
        //add
        ll.addFirst(1);
        ll.addFirst(2);
        ll.addFirst(3);
        ll.addFirst(4);
        ll.addFirst(5);

        ll.print();
        ll.head=ll.mergeSort(ll.head);
        ll.print();

        }
    }