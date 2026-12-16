package labs.Lab8;
/*Системот за следење на базата на податоци ги чува времињата на извршување (во ms) на бавните барања во низа организирана како max-heap: елементот на позиција i (броено од 0) има деца на позиции 2i+1 и 2i+2, и секој елемент е поголем или еднаков на своите деца. Системот прима N наредби, една по една:

DODADI x – пристигнало ново бавно барање со време x. Тоа се става на крајот на низата и се качува: додека е строго поголемо од својот родител (позиција (i+1)/2−1), си ги заменуваат местата.
NAJBAVNO – да се испечати времето на најбавното барање (без да се отстрани).
OPTIMIZIRAJ – најбавното барање е оптимизирано: се печати неговото време и се отстранува. Последниот елемент од низата се става на позиција 0 и се спушта: ако некое од децата е поголемо од него, се заменува со поголемото дете (ако децата се еднакви, со левото), сè додека не е поголем или еднаков на своите деца.
Ако за NAJBAVNO или OPTIMIZIRAJ нема ниту едно барање, се печати PRAZNO. На крајот да се испечати содржината на низата. Не смеат да се користат готови структури (PriorityQueue) ниту сортирање.

Влез: Во првата линија е даден бројот на наредби N, а во секоја од следните N линии по една наредба.

Излез: За секоја наредба NAJBAVNO и OPTIMIZIRAJ, во посебна линија, времето на најбавното барање или PRAZNO. Во последната линија елементите на низата по редослед на позициите, одделени со празно место, или PRAZNO ако е празна.

Објаснување на првиот пример: По DODADI 12 низата е 12. DODADI 40: 40 е на крајот, поголемо од родителот 12, па се качува: 40 12. DODADI 7: 40 12 7. NAJBAVNO печати 40. DODADI 33: 33 е на позиција 3, родителот е 12 (позиција 1), се заменуваат; родителот 40 е поголем, па застанува: 40 33 7 12. OPTIMIZIRAJ печати 40; последниот елемент 12 оди на позиција 0 и се спушта под поголемото дете 33: 33 12 7.
DODADI 25: се качува над 12: 33 25 7 12. NAJBAVNO печати 33. На крајот низата е 33 25 7 12.*/

import java.util.*;

class Heap<E extends Comparable<E>> {

    private E elements[];
    private int size;

    @SuppressWarnings("unchecked")
    public Heap(int capacity) {
        elements = (E[]) new Comparable[capacity];
        size = 0;
    }

    public int getParent(int i) {
        return (i + 1) / 2 - 1;
    }

    public int getLeft(int i) {
        return (i + 1) * 2 - 1;
    }

    public int getRight(int i) {
        return (i + 1) * 2;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public E getAt(int i) {
        return elements[i];
    }

    void swap(int i, int j) {
        E tmp = elements[i];
        elements[i] = elements[j];
        elements[j] = tmp;
    }

    // go dodava x vo heap-ot
    public void insert(E x) {
        elements[size] = x;
        int i = size;
        size++;

        while (i > 0 && elements[i].compareTo(elements[getParent(i)]) > 0) {
            int parent = getParent(i);
            swap(i, parent);
            i = parent;
        }
    }

    // go vrakja najgolemiot element (bez da go otstrani)
    public E getMax() {
        if (isEmpty()) return null;
        return elements[0];
    }

    // go otstranuva i vrakja najgolemiot element
    public E removeMax() {
        if (isEmpty()) return null;

        E max = elements[0];

        elements[0] = elements[size - 1];
        size--;

        int i = 0;

        while (getLeft(i) < size) {
            int left = getLeft(i);
            int right = getRight(i);

            int largerChild = left;

            // If right exists and is strictly greater, choose right.
            // If equal, we keep the left child.
            if (right < size &&
                    elements[right].compareTo(elements[left]) > 0) {
                largerChild = right;
            }

            // If parent is already >= its largest child, stop.
            if (elements[i].compareTo(elements[largerChild]) >= 0) {
                break;
            }

            swap(i, largerChild);
            i = largerChild;
        }

        return max;
    }
}

@SuppressWarnings("unchecked")
public class MyLab1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        Heap<Integer> heap = new Heap<>(n);

        for (int i = 0; i < n; i++) {
            String op = sc.next();

            if (op.equals("DODADI")) {
                int x = sc.nextInt();
                heap.insert(x);
            }
            else if (op.equals("NAJBAVNO")) {
                Integer max = heap.getMax();

                if (max == null) {
                    System.out.println("PRAZNO");
                } else {
                    System.out.println(max);
                }
            }
            else if (op.equals("OPTIMIZIRAJ")) {
                Integer max = heap.removeMax();

                if (max == null) {
                    System.out.println("PRAZNO");
                } else {
                    System.out.println(max);
                }
            }
        }

        // Print the heap's underlying array.
        if (heap.isEmpty()) {
            System.out.println("PRAZNO");
        } else {
            for (int i = 0; i < heap.size(); i++) {
                if (i > 0) System.out.print(" ");
                System.out.print(heap.getAt(i));
            }
            System.out.println();
        }
    }
}
