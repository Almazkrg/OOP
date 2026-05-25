import java.util.Arrays;
public class SimpleArrayCollection<E> implements MyCollection<E> {
    private Object[] data;
    private int size;
    public SimpleArrayCollection() {
        data = new Object[10];
        size = 0;
    }
    @Override
    public boolean add(E element) {
        if (size == data.length) {
            data = Arrays.copyOf(data, data.length * 2);
        }
        data[size++] = element;
        return true;
    }
    @Override
    public boolean remove(E element) {
        for (int i = 0; i < size; i++) {
            if ((data[i] == null && element == null) ||
                    (data[i] != null && data[i].equals(element))) {
                for (int j = i; j < size - 1; j++) {
                    data[j] = data[j + 1];
                }
                data[size - 1] = null;
                size--;
                return true;
            }
        }
        return false;
    }
    @Override
    public boolean contains(E element) {
        for (int i = 0; i < size; i++) {
            if ((data[i] == null && element == null) ||
                    (data[i] != null && data[i].equals(element))) {
                return true;
            }
        }
        return false;
    }
    @Override
    public int size() {
        return size;
    }
    @Override
    public boolean isEmpty() {
        return size == 0;
    }
    @Override
    public void clear() {
        for (int i = 0; i < size; i++) {
            data[i] = null;
        }
        size = 0;
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            sb.append(data[i]);
            if (i < size - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }
}