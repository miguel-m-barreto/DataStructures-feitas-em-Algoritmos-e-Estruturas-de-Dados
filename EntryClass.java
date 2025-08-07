package dataStructures;

public class EntryClass<K,V> implements Entry{

    static final long serialVersionUID = 0L;

    K key;
    V value;
    public EntryClass(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public K getKey(){
        return key;
    }

    public V getValue(){
        return value;
    }

    @Override
    public void setKey(Object newKey) {
        key = (K) newKey;
    }

    @Override
    public void setValue(Object newValue) {
        value = (V) newValue;

    }
}
