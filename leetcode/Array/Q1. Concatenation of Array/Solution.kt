class Solution {
    fun getConcatenation(nums: IntArray): IntArray {
        var result = mutableListOf<Int>()
        val numsSize = nums.size*2
        for(index in 0..<numsSize) {
            var i = 0
            if(index!=0) {
                i = index%nums.size
            }
            result.add(nums[i])
        }
        return result.toIntArray()
    }
}
