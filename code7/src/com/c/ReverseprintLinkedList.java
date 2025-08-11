package com.c;

class Node {
	int data;
	Node next;

	Node(int data) {
		this.data = data;
		this.next = null;
	}
}

public class ReverseprintLinkedList {
	Node head;

	// Insert at end
	public void insert(int data) {
		Node newNode = new Node(data);
		if (head == null) {
			head = newNode;
			return;
		}
		Node temp = head;
		while (temp.next != null) {
			temp = temp.next;
		}
		temp.next = newNode;
	}

	// Print in reverse using recursion
	public void printReverse(Node node) {
		if (node == null)
			return;
		printReverse(node.next);
		System.out.print(node.data + " ");
	}

	// Display normally
	public void display() {
		Node temp = head;
		while (temp != null) {
			System.out.print(temp.data + " ");
			temp = temp.next;
		}
		System.out.println();
	}

	public static void main(String[] args) {
		ReverseprintLinkedList list = new ReverseprintLinkedList();
		list.insert(10);
		list.insert(20);
		list.insert(30);
		list.insert(40);
		System.out.println("Original List:");
		list.display();

		System.out.println("Reversed Print:");
		list.printReverse(list.head);
	}
}
