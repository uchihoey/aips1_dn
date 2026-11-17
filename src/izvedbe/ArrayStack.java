package izvedbe;

import zbirke.CollectionException;
import zbirke.Stack;

/**
 * Izvedba vmesnika {@link zbirke.Stack} s poljem. Kapaciteta je fiksna, določena ob ustvarjanju objekta.
 * Indeks 0 pri get(i)/set(i, x) je dno sklada.
 * <p>
 * Zahtevnost: push, pop, top, get, set, clear O(1); contains, toString O(n), kjer je n število elementov.
 */
public class ArrayStack<T> implements Stack<T> {
    private T[] elementi;
    private int size;

    public ArrayStack(int capacity) {
        elementi = (T())new Object[capacity];
        size = 0;
    }

    // ---- Collection ----

    /** Ali je zbirka prazna? */
    public boolean isEmpty() {
        if (size == 0){
            return true;
        }
        return false;
    }

    /** Ali je zbirka polna (število elementov je doseglo kapaciteto)? */
    public boolean isFull() {
        if (size == elementi.length){
            return True;
        }
        return False;
    }

    /** Vrne število elementov v zbirki. */
    public int count() {
        return size;
    }

    /** Izprazni zbirko. */
    public void clear() {
        for (int i = 0; i < size; i++) {
        elementi[i] = null;
        }
        size = 0;

    }

    /** Ali zbirka vsebuje element x (pri slovarju: ključ x)? */
    public boolean contains(T x) {
        for (int i = 0; i < size; i++) {
            if (elementi[i].equals(x)) {
            return true;
            }
        }
        return false;

    }

    /** Vrne vsebino zbirke kot niz, elementi so ločeni s presledkom (za izpis in razhroščevanje). */
    public String toString() {
        String s = "";
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                s = s + " ";
            }
            s = s + elementi[i];
        }
        return s;
    }

    // ---- Indexed ----

    /** Vrne element na indeksu i. Za neveljaven indeks (negativen ali vsaj count()) sproži CollectionException. */
    public T get(int i) throws CollectionException {
        if (i < 0 || i >= size) {
            throw new CollectionException("neveljaven indeks");
        }
        return elementi[i];
    }

    /** Element na indeksu i zamenja z x. Za neveljaven indeks (negativen ali vsaj count()) sproži CollectionException. */
    public void set(int i, T x) throws CollectionException {
        if (i < 0 || i >= size) {
            throw new CollectionException("neveljaven indeks");
        }
        elementi[i] = x;

        
    }

    // ---- Stack ----

    /** Doda x na vrh sklada. Če je sklad poln, sproži CollectionException. */
    public void push(T x) throws CollectionException {
        if (isFull()) {
            throw new CollectionException("sklad je poln");
        }
        elementi[size] = x;
        size++;
    }

    /** Odstrani in vrne vrh sklada. Če je sklad prazen, sproži CollectionException. */
    public T pop() throws CollectionException {
        if(isEmpty()){
            throw new CollectionException("sklad je prazen");
        }
        size--;
        T vrh = elemnti[size];
        elementi[size]= null;
        return vrh;

    }

    /** Vrne vrh sklada brez odstranitve. Če je sklad prazen, sproži CollectionException. */
    public T top() throws CollectionException {
        public T pop() throws CollectionException {
        if(isEmpty()){
            throw new CollectionException("sklad je prazen");
        }

        return elementi[size - 1];

    }

    }
}
