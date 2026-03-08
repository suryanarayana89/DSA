package com.sa.linkedList;

public class LinkedList {

    private Node head;
    private Node tail;
    private int length;

    public LinkedList(int value){
        Node newNode = new Node(value);
        head = newNode;
        tail = newNode;
        length = 1;
    }

    public void printList(){
        Node temp = head;
        while(temp!=null){
            System.out.println(temp.value+" ");
            temp=temp.next;
        }

        if(head == null){
            System.out.println("LL is empty");
        }
    }

    public void getHead() {
        System.out.println("Head :"+ head.value);
    }

    public void getTail() {
        System.out.println("Tail :"+ tail.value);
    }

    public void getLength() {
        System.out.println("Length of LL: "+length);
    }

    public void append(int value){
        Node newNode = new Node(value);
        // if length is ZERO, that means LL is Emplty
        // newNode will be the head and the tail
        if (length == 0){
            head = newNode;
            tail = newNode;
        }else{
            //adding new value at the end of the com.dsa.linkedList.LinkedList
            // you set the tail of LL to the new Node
            tail.next = newNode;
            tail = newNode;
        }
        // in either the cases, adding new node increment length by 1
        length++;
    }

    // removing the last node
    //  => identify the node before tail
    //  => set the node to tail and tail.next to null
    public Node removeLast(){
        Node temp = null;
        if(length == 0){
            System.out.println("LL is empty, last node cannot be removed" );
            return null;
        }else{
            //traverse the list to the place jst before the tail
            // set the n-1 to tail
            temp = head;
            Node pre = head;
            while(temp.next != null){
                pre = temp.next;
                temp = temp.next;
            }
            tail = pre;
            tail.next=null;
            length--;
            if(length == 0){
                head = null;
                tail = null;
            }
        }
        return temp;
    }

    public void prepend(int value){
        Node newNode = new Node(value);
        if(length == 0){
            head = newNode;
            tail = newNode;
            length++;
        }else{
            // there is existing nodes in the linked list which means there is already a head
            // newNode should become head
            // existing head should become head's next
            Node postNode = head;
            head = newNode;
            head.next = postNode;
            length++;
        }
    }

    public Node removeFirst(){
        //first check of LL is empty
        Node temp = null;
        if(length == 0){
            System.out.println("LL is empty, removeFirst cannot be processed");
        }else{
            //get the current head
            // store in temp
            // get the head.next and set it to head
            // temp.next  = null
            temp = head;
            head = head.next;
            temp.next = null;
            length--;
            // since tail is pointing to the node, set tail to null when length is ZERO
            if(length == 0){
                tail = null;
            }
        }
        return temp;
    }

    public Node get(int index){
        if(index < 0 || index >=length){
            return null;
        }
        Node temp = head;
        for (int i=0;i<index;i++){
            temp = temp.next;
        }
        return  temp;
    }

    public boolean set(int index, int value){
        Node temp = get(index);
        if(temp!=null){
            temp.value = value;
            return  true;
        }
        return false;
    }

    public boolean insert(int index, int value){
        if(index<0 || index>length) return false;

        if(index == 0){
            prepend(value);
            return true;
        }

        if(index == length){
            append((value));
            return true;
        }

        Node newNode = new Node(value);
        Node temp = get(index-1);
        newNode.next = temp.next;
        temp.next = newNode;
        length++;
        return true;
    }

    public Node remove(int index){
        Node temp = null;
        //removeFirst
        if(index < 0){
            System.out.println("Index cannot be less than 0");
            return null;
        }

        if(index == 0){
            temp = removeFirst();
            if(temp!=null){
                System.out.println("Removed First node");
                return temp;
            }
        }

        //removeLast
        if(index == length-1){
            temp = removeLast();
            if(temp!=null){
                System.out.println("Removed Last node");
                return temp;
            }
        }

        // remove in the middle
        // traverse till the index
        // temp will be index-1 and temp.next = index.next
        //index.next = null
        Node prev = get(index-1);
        temp = prev.next;
        prev.next = temp.next;
        temp.next = null;
        return temp;
    }

    public void reverse(){
        //interchange head and tail
        Node temp = head;
        head = tail;
        tail = temp;



    }


        public static void main(String[] args) {

            LinkedList myLinkedList = new LinkedList(1);
            myLinkedList.append(2);
            myLinkedList.append(3);
            myLinkedList.append(4);
            myLinkedList.printList();

            System.out.println("remove :" +myLinkedList.remove(2).value);
            myLinkedList.printList();


//        com.dsa.linkedList.LinkedList myLinkedList = new com.dsa.linkedList.LinkedList(1);
//
//        myLinkedList.append(2);
//        myLinkedList.prepend(0);
//        myLinkedList.printList();
//        myLinkedList.getLength();
//
//            System.out.println("Get Index of 1: "+myLinkedList.get(2).value);

//        myLinkedList.removeFirst();;
//        myLinkedList.printList();
//        myLinkedList.getLength();
//        System.out.println("LL after adding new node: ");
//        myLinkedList.printList();
//
//        System.out.println("node removed : "+ myLinkedList.removeLast().value);
//        myLinkedList.printList();
//
//        System.out.println("node removed : "+ myLinkedList.removeLast().value);
//        myLinkedList.printList();
//
//        System.out.println("node removed : "+ myLinkedList.removeLast());
//        myLinkedList.printList();
    }
}
