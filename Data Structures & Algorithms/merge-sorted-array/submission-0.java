class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        
        int[] arr = new int[m + n];

        int l = 0;
        int r = 0;
        int k = 0;

        while (l < m && r < n) {

            if (nums1[l] <= nums2[r]) {
                arr[k] = nums1[l];
                l++;
            } else {
                arr[k] = nums2[r];
                r++;
            }
            k++;
        }

        while (l < m) {
            arr[k] = nums1[l];
            l++;
            k++;
        }

        while (r < n) {
            arr[k] = nums2[r];
            r++;
            k++;
        }

        for (int i = 0; i < m + n; i++) {
            nums1[i] = arr[i];
        }
    }
}