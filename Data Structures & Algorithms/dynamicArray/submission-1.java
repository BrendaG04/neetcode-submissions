class DynamicArray {
    int size = 0;
    int capacity = 0;
    int [] arr ;

    //Constructor default
    public DynamicArray(int capacity) {
        this.capacity = capacity;
        this.size = 0;
        this.arr = new int [capacity];
    }

    //get value at i-th element
    public int get(int i) {
        return arr[i]; 
    }

    //insert n value at index i-th
    public void set(int i, int n) {
        arr[i] = n ; 
    }

    //Insert n at the end of array
    public void pushback(int n) {
        if (size >= capacity){
            resize();
        }
        arr[size] = n;
        size++;
    }

    //Remove the last element inthe array
    public int popback() {
        if (size > 0){
            //delete the last element
            size--;
        }
        return arr[size];
    }

    //resize list if it reaches capacity
    private void resize() {
        capacity = capacity * 2;
        int [] newArr = new int [capacity];
        for (int i = 0 ; i < size ; i++){
            newArr[i] = arr[i];
        }
        arr = newArr;
    }

    //get size 
    public int getSize() {
        return size;
    }

    //get Capacity
    public int getCapacity() {
        return capacity;
    }
}
