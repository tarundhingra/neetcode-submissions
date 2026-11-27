class DynamicArray {
    private int[] empty;
    private int size;
    public DynamicArray(int capacity) {
          
          empty = new int[capacity];
          size=0;
    }

    public int get(int i) {
        return empty[i];

    }

    public void set(int i, int n) {
        //   int temp=n;
          empty[i]=n;

    }

    public void pushback(int n) {
        if(size==empty.length){
            resize();
        }
          empty[size]=n;
          size++;

    }

    public int popback() {
          size--;
          return empty[size];
    }

    private void resize() {
         int new_arr[] = new int[empty.length*2];
         for(int i=0;i<empty.length;i++){
              new_arr[i]=empty[i];
         }
         empty=new_arr;
    }

    public int getSize() {
           return size;
    }

    public int getCapacity() {
         return empty.length;
    }
}
