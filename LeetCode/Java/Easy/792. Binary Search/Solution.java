
class Solution {

    public int search(int[] arr, int target) {
        return binarySearch(arr, 0, arr.length - 1, target);
    }

    public int binarySearch(int[] arr, int low, int high, int target) {

        if (low > high) {
            return -1;
        }

        int mid = (low + high) / 2;

        if (arr[mid] == target) {
            return mid;
        }

        else if (target > arr[mid]) {
            return binarySearch(arr, mid + 1, high, target);
        }

        else {
            return binarySearch(arr, low, mid - 1, target);
        }
    }
}
