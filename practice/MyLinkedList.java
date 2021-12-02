import java.io.*;
// Java program to implement
// a Singly Linked List
public class LinkedList {
   
    Node head; // head of list
   
    // Linked list Node.
    // This inner class is made static
    // so that main() can access it
    static class Node {
   
        int data;
        Node next;
   
        // Constructor
        Node(int d)
        {
            data = d;
            next = null;
        }
    }
   
    // Method to insert a new node
    public static LinkedList insert(LinkedList list, int data)
    {
        // Create a new node with given data
        Node new_node = new Node(data);
        new_node.next = null;
   
        // If the Linked List is empty,
        // then make the new node as head
        if (list.head == null) {
            list.head = new_node;
        }
        else {
            // Else traverse till the last node
            // and insert the new_node there
            Node last = list.head;
            while (last.next != null) {
                last = last.next;
            }
   
            // Insert the new_node at last node
            last.next = new_node;
        }
   
        // Return the list by head
        return list;
    }
   
    // Method to print the LinkedList.
    public static void printList(LinkedList list)
    {
        Node currNode = list.head;
    
        System.out.print("LinkedList: ");
    
        // Traverse through the LinkedList
        while (currNode != null) {
            // Print the data at current node
            System.out.print(currNode.data + " ");
    
            // Go to next node
            currNode = currNode.next;
        }
    }
    
    // Driver code
    public static void main(String[] args)
    {
        /* Start with the empty list. */
        LinkedList list = new LinkedList();
   
        //
        // ******INSERTION******
        //
   
        // Insert the values
        list = insert(list, 1);
        list = insert(list, 2);
        list = insert(list, 3);
        list = insert(list, 4);
        list = insert(list, 5);
        list = insert(list, 6);
        list = insert(list, 7);
        list = insert(list, 8);
   
        // Print the LinkedList
        printList(list);
    }
}


/*import java.util.*;

import java.io.*;
import java.util.LinkedList;
   
class MyLinkedList {
    Node first; // head of list
    Node last;
    int size;

    public static LinkedList<Integer> list = new LinkedList<Integer>();
   
    MyLinkedList (){
        first = null;
        last = null;
        size = 0;
    }

    static class Node {
        int value;
        Node left;
        Node right;
        Node(int x)
        {
            value = x;
            left = null;
            right = null;
        }

        Node getRight(){
            Node temp = first;
            Node result = null;
            while ()

        }

        void setRight(Node right){

        }

        Node getLeft(){

        }

        void setLeft(Node left){

        }
    }
    
    public static MyLinkedList add(Integer data, int index)
    {
        Node new_node = new Node(data);
        new_node.right = null;
   
        if (list.first == null) {
            list.first = new_node;
        }
        else {
            last = list.first;
            while (last.right != null) {
                last = last.right;
            }
            last.right = new_node;
        }
        return list;
    }
   
  

    Node remove_val (Integer val){
        Node head = first;
        int cnt =0;
        while (!head){
            if (head.value = val){
        
                cnt++;
            }
        }
        if (cnt == 0){
            System.out.println("Not found");
        }
        
    }

    Node remove_index (int index){
        list.remove(index);
    }

    Node get_val (Integer val){
        Node head = first;
        int cnt =0;
        while (!head){
            if (head.value == val){
                System.out.println(val);
                cnt++;
            }
        }
        if (cnt == 0){
            System.out.println("Not found");
        }
    }

    Node get_index (int index){
        return list.get(index);
    }

    public static void main(String[] args)
    {
        list.add(78);
        list.add(1, 45);
    }
}
*/