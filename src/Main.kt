import linkedlist.LinkedList

fun main() {


    val list = LinkedList(4)

    list.append(10)
    list.append(20)
    list.prepend(5)
    list.insert(2, 2)

    print("Initial list: ")
    list.printList() // 5 -> 10 -> 20 -> 30 -> null


}
