package searching

class SearchingProgram {

    // Linear Search: Find an Element in an Unsorted Array (returns index, or -1 if not found)
    fun linearSearch(nums: IntArray, target: Int): Int {
        for (i in nums.indices) {
            if (nums[i] == target) {
                return i
            }
        }

        return -1
    }

    // Linear Search: Find an Element in a Sorted Array (returns index, or -1 if not found)
    fun linearSearchSorted(nums: IntArray, target: Int): Int {
        for (i in nums.indices) {
            if (nums[i] == target) {
                return i
            }
            // Early exit optimization: since the array is sorted in ascending order,
            // no subsequent element can equal target once nums[i] > target
            if (nums[i] > target) {
                return -1
            }
        }

        return -1
    }

    // Binary Search: Find an Element in a Sorted Array (returns index, or -1 if not found)
    fun binarySearch(nums: IntArray, target: Int): Int {
        var left = 0
        var right = nums.lastIndex

        while (left <= right) {
            val mid = left + (right - left) / 2

            if (nums[mid] == target) {
                return mid
            } else if (nums[mid] < target) {
                left = mid + 1
            } else {
                right = mid - 1
            }
        }

        return -1
    }
}