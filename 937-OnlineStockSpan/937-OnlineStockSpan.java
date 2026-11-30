// Last updated: 11/30/2026, 7:11:22 PM
class Pair {
    int price;
    int index;

    Pair(int price, int index){
        this.price = price;
        this.index = index;
    }
}

class StockSpanner {
    Deque<Pair> st; 
    int index;
    public StockSpanner() {
        st = new ArrayDeque<>();
        index = -1;
    }
    
    public int next(int price) {
        index++;
        while(!st.isEmpty() && price >= st.peek().price) st.pop();
        int ans = index - (st.isEmpty() ? -1 : st.peek().index);
        st.push(new Pair(price, index));
        return ans;
    }
}

/**
 * Your StockSpanner object will be instantiated and called as such:
 * StockSpanner obj = new StockSpanner();
 * int param_1 = obj.next(price);
 */