package labs.Lab5;

/*По првиот колоквиум по АПС, n студенти се рангирани од 1 до n (студентот со ранг 1 има најмногу поени, нема двајца студенти со ист ранг). По вториот колоквиум е направена нова ранг-листа. Асистентот ги запишал студентите по редоследот од новата ранг-листа и за секој студент го запишал неговиот ранг од првиот колоквиум. Така добил низа од n различни цели броеви од 1 до n.

Велиме дека двајца студенти ги замениле местата ако студентот што е повисоко на новата ранг-листа имал полош (поголем) ранг на првиот колоквиум. Со други зборови, се бара бројот на парови (i, j) со i < j за кои a[i] > a[j].

Да се напише програма што ќе го пресмета бројот на парови студенти што ги замениле местата. Студентите може да бидат до 70 000, па програмата треба да работи во најлош случај во време O(n log n).

Влез:

Во првиот ред е даден бројот n (1 ≤ n ≤ 70 000) — бројот на студенти.
Во вториот ред се дадени n различни цели броеви од 1 до n — ранговите од првиот колоквиум, по редоследот на новата ранг-листа.
Излез:

Во единствениот ред од излезот да се испечати бројот на парови студенти што ги замениле местата. Внимавајте: резултатот може да биде поголем од најголемата вредност на int.

Пример:

Влез:

5
3 1 5 2 4
Излез:

4
Паровите се (3, 1), (3, 2), (5, 2) и (5, 4).*/

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class MyLab1 {

    /* n^2 solution
    public static long countSwappedPairs(int[] ranks) {
        long counter =0;
        int n = ranks.length;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (ranks[i] < ranks[j]) {
                    counter++;
                }
            }
        }

        return counter;
    }
    */

    public static long countSwappedPairs(int[] ranks) {
        int[] temp = new int[ranks.length];

        return mergeSort(ranks, temp, 0, ranks.length - 1);
    }

    private static long mergeSort(int[] arr, int[] temp, int left, int right) {

        if (left >= right) {
            return 0;
        }

        int mid = left + (right - left) / 2;

        long counter = 0;

        counter += mergeSort(arr, temp, left, mid);
        counter += mergeSort(arr, temp, mid + 1, right);

        counter += merge(arr, temp, left, mid, right);

        return counter;
    }

    private static long merge(int[] arr, int[] temp,
                              int left, int mid, int right) {

        int i = left;
        int j = mid + 1;
        int k = left;

        long counter = 0;

        while (i <= mid && j <= right) {

            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];

                counter += mid - i + 1;
            }
        }

        while (i <= mid) {
            temp[k++] = arr[i++];
        }

        while (j <= right) {
            temp[k++] = arr[j++];
        }

        for (int x = left; x <= right; x++) {
            arr[x] = temp[x];
        }

        return counter;
    }

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(
                new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine().trim());

        int[] ranks = new int[n];

        StringTokenizer st = new StringTokenizer(br.readLine());

        for (int i = 0; i < n; i++) {
            ranks[i] = Integer.parseInt(st.nextToken());
        }

        System.out.println(countSwappedPairs(ranks));
    }
}


