// Last updated: 12/5/2026, 7:20:16 PM

class PeekingIterator implements Iterator<Integer> {

    private Iterator<Integer> iter;
    private Integer nextElement;
    private boolean available;

    public PeekingIterator(Iterator<Integer> iterator) {
        this.iter = iterator;

        if(iter.hasNext()) {
            nextElement = iter.next();
            available = true;
        }
    }

    public Integer peek() {
        return nextElement;
    }

    @Override
    public Integer next() {
        Integer result = nextElement;

        if(iter.hasNext()) {
            nextElement = iter.next();
        } else {
            available = false;
        }

        return result;
    }

    @Override
    public boolean hasNext() {
        return available;
    }
}
