package linkedlist

class LinkedList(value: Int) {

    class Node(var value: Int) {
        var next: Node? = null
    }

    private var head: Node? = null
    private var tail: Node? = null
    private var length: Int = 0

    init {
        val newNode = Node(value)
        head = newNode
        tail = newNode
        length = 1
    }

    // Helper: Get node at a specific index - O(n)
    fun get(index: Int): Node? {
        if (index < 0 || index >= length) return null
        var temp = head
        for (i in 0 until index) {
            temp = temp?.next
        }
        return temp
    }

    // 1. Add a node at the end of the list - O(1) using tail
    fun append(value: Int) {
        val newNode = Node(value)
        if (length == 0) {
            head = newNode
            tail = newNode
        } else {
            tail?.next = newNode
            tail = newNode
        }
        length++
    }

    // 2. Add a node at the beginning of the list - O(1)
    fun prepend(value: Int) {
        val newNode = Node(value)
        if (length == 0) {
            head = newNode
            tail = newNode
        } else {
            newNode.next = head
            head = newNode
        }
        length++
    }

    // 3. Insert a node at a specific index - O(n)
    fun insert(index: Int, value: Int): Boolean {
        if (index < 0 || index > length) return false

        if (index == 0) {
            prepend(value)
            return true
        }
        if (index == length) {
            append(value)
            return true
        }

        val newNode = Node(value)
        val temp = get(index - 1)
        newNode.next = temp?.next
        temp?.next = newNode
        length++
        return true
    }

    // 4. Print the entire list - O(n)
    fun printList() {
        var current = head
        while (current != null) {
            print("${current.value} -> ")
            current = current.next
        }
        println("null")
    }
}