package stack_and_queue

class StackAndQueueProgram {

    // Stack: Longest Valid Parentheses
    fun longestValidParentheses(s: String): Int {
        val stack = ArrayDeque<Int>()
        stack.addLast(-1) // Sentinel base index before the current valid substring
        var maxLength = 0

        for (i in s.indices) {
            if (s[i] == '(') {
                stack.addLast(i)
            } else {
                stack.removeLast()

                if (stack.isEmpty()) {
                    // Unmatched ')' becomes the new boundary index
                    stack.addLast(i)
                } else {
                    // Current index minus the index right before the valid block
                    maxLength = maxOf(maxLength, i - stack.last())
                }
            }
        }

        return maxLength
    }
}