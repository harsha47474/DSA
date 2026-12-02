// Last updated: 12/2/2026, 10:20:00 AM
class MedianFinder {
    // initializes two priority queue 
    PriorityQueue<Integer> leftMaxHeap;
    PriorityQueue<Integer> rightMinHeap;

    public MedianFinder() {
        this.leftMaxHeap = new PriorityQueue<>(Collections.reverseOrder());
        this.rightMinHeap = new PriorityQueue<>();
    }

    public void addNum(int num) {

        // if left heap is empty or left heap top element is less than num then we put it in right heap
        if (leftMaxHeap.isEmpty() || leftMaxHeap.peek() < num) {
            rightMinHeap.offer(num);
        } else {
            leftMaxHeap.offer(num);
        }

        // if size of righ heap becomes greater the left heap then remove one element from right heap and insert it in left heap
        if (rightMinHeap.size() > leftMaxHeap.size()) {
            int nm = rightMinHeap.poll();
            leftMaxHeap.offer(nm);
        }
        // if left heap size is greater than 1 to the right heap then remove from left heap and offer it to the right heap 
        else if (leftMaxHeap.size() > rightMinHeap.size() + 1) {
            rightMinHeap.offer(leftMaxHeap.poll());
        }
    }

    public double findMedian() {
        // if both are equal sizes then the size is even and the median is the mean of mid numbers else return the left heap top element
        if (leftMaxHeap.size() == rightMinHeap.size()) {
            double ans = (leftMaxHeap.peek() + rightMinHeap.peek()) / 2.0;
            return ans;
        } else {
            return leftMaxHeap.peek() / 1.0;
        }
    }
}

/**
 * Your MedianFinder object will be instantiated and called as such:
 * MedianFinder obj = new MedianFinder();
 * obj.addNum(num);
 * double param_2 = obj.findMedian();
 */