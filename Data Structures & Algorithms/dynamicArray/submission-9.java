class DynamicArray {

    private int capacity;
    private int [] arr;
    private int length;

    public DynamicArray(int capacity) {
        this.length = 0;
        this.capacity = capacity;
        this.arr = new int [this.capacity];
    }

    public int get(int i) {
        return arr[i];
    }

    public void set(int i, int n) {
        arr[i] = n;
    }

    public void pushback(int n) {
        //consider increasing lenth
        //consider resize
        if (length == capacity){
            resize();
        }
        arr[length] = n ;
        length++;
    }

    public int popback() {
        //return element
        //consdier decrementing length
        if (length > 0){
            length--;
        }
        return arr[length];
    }

    private void resize() {
        //cosider dobulign capacity
        //create new array w correct capacity
        //trasnfer values from old to new array
        //replace old arr w new arr
        capacity = capacity * 2;
        int [] newA = new int [capacity];

        for (int i  = 0; i < length ; i++){
            newA[i] = arr[i];
        }
        arr = newA;

    }

    public int getSize() {
        return length;
    }

    public int getCapacity() {
        return capacity;
    }
}
