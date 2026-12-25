class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1;       // Last valid element in nums1
        int j = n - 1;       // Last element in nums2
        int k = m + n - 1;   // Last write position in nums1

        // Compare from the back and place the larger element at k
        while (i >= 0 && j >= 0) {
            if (nums1[i] > nums2[j]) {
                nums1[k] = nums1[i];
                k--;
                i--;
            } else { // nums1[i] < nums2[j]
                nums1[k] = nums2[j];
                k--;
                j--;
            }
        }

        // If nums2 still has remaining elements, copy them over
        // (If nums1 has remaining elements, they are already in the right place)
        while (j >= 0) {
            nums1[k] = nums2[j];
            k--;
            j--;
        }
    }
}
