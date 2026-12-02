package dadeniVezbi.courses2026_27.SecondPartialExamExercises;
/*Даден е стринг. Треба да се најде најчестиот под-стринг кој е дел од него и да се испечати. Доколку два под-стринга се исто фреквентни, тогаш се печати подолгиот. Доколку и овој услов го исполнуваат тогаш се печати лексикографски помалиот.

Пример: За стрингот "abc" под-стрингови се "a", "b", "c", "ab", "bc", "abc". Сите имаат иста честота па затоа се печати најдолгиот "abc".

*/
import java.util.*;

public class MostFrequentSubstring {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        HashMap<String, Integer> map = new HashMap<>();

        // Generate all substrings
        for (int i = 0; i < s.length(); i++) {
            for (int j = i + 1; j <= s.length(); j++) {
                String sub = s.substring(i, j);

                map.put(sub, map.getOrDefault(sub, 0) + 1);
            }
        }

        String result = "";
        int maxFrequency = 0;

        // Find the best substring
        for (String sub : map.keySet()) {
            int frequency = map.get(sub);

            if (frequency > maxFrequency ||
                    (frequency == maxFrequency && sub.length() > result.length()) ||
                    (frequency == maxFrequency && sub.length() == result.length()
                            && sub.compareTo(result) < 0)) {

                maxFrequency = frequency;
                result = sub;
            }
        }

        System.out.println(result);
    }
}
