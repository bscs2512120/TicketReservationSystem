public class MyArrayList<T> {
    private Object[] data = new Object[10];
    private int size = 0;

    public void add(T item) {
        if (size == data.length) {
            Object[] newData = new Object[data.length * 2];
            for (int i = 0; i < size; i++) {
                newData[i] = data[i];
            }
            data = newData;
        }
        data[size++] = item;
    }

    @SuppressWarnings("unchecked")
    public T get(int index) {
        return (T) data[index];
    }

    public void set(int index, T item) {
        data[index] = item;
    }

    public int size() {
        return size;
    }
}
