package dadeniVezbi.courses2026_27.SecondPartialExamExercises;
import dataStructures.OBHT;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/*Потребно е да се направи проверка на текст даден на англиски, дали е во ред напишан (односно дали правилно се напишани зборовите). За таа цел прво се даваат речник на зборови (односно листа на зборови кои ги содржи англискиот јазик), а потоа се дава текст. Како резултат треба да се испечатат сите зборови кои се направилно напишани или ги нема во речникот.

Влез: Прво се дава број N на поими кои ќе ги содржи речникот, а во наредните N реда се дадени зборовите кои ги содржи англискиот јазик. Потоа се дава еден текст, кој треба да се провери дали е правилно напишан.

Излез: Се печати листа на зборови кои се неправилно напишани (секој во посебен ред). Доколку сите зборови се добро напишани се печати: Bravo.

Забелешка: Треба да се игнорираат интерпункциски знаци како точка (.), запирка (,), извичник (!) и прашалник (?). Исто така да се внимава на голема и мала буква, односно иако зборовите во речникот се со мали букви, во реченица може да појават со голема почетна буква и притоа се сметаат за точни. Работете со хеш табела со отворени кофички. Сами треба да го одредите бројот на кофички и хеш функцијата.*/
public class Spelling {
    static class Word implements Comparable<Word> {
        String word;

        public Word(String word) {
            this.word = word;
        }

        @Override
        public boolean equals(Object obj) {
            Word temp = (Word) obj;
            return this.word.equals(temp.word);
        }

        @Override
        public int hashCode() {
            int hash = 0;
            for (int i = 0; i < word.length(); i++) {
                hash += word.charAt(i); //Збир на ASCII вредностите на сите карактери
            }
            hash += word.length(); //Должина на зборот

            return hash;
        }

        @Override
        public String toString() {
            return word;
        }

        @Override
        public int compareTo(Word arg0) {
            return word.compareTo(arg0.word);
        }
    }

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int N = Integer.parseInt(br.readLine());
        OBHT<Word, String> hashtable = new OBHT<Word, String>(2 * N);

        for (int i = 0; i < N; i++) {
            Word word = new Word(br.readLine());
            String newWord = word.word.toLowerCase().replaceAll("\\?",
                    "").replaceAll("\\!", "").replaceAll("\\.",
                    "").replaceAll("\\,", "");
            hashtable.insert(new Word(newWord), word.word.replaceAll("\\?",
                    "").replaceAll("\\!", "").replaceAll("\\.",
                    "").replaceAll("\\,", ""));
        }

        String text = br.readLine();
        String[] p = text.split(" ");
        int m = 0;

        for (int i = 0; i < p.length; i++) {
            String original = p[i];
            p[i] = p[i].toLowerCase().replaceAll("\\?", "").replaceAll("\\!",
                    "").replaceAll("\\.", "").replaceAll("\\,", "");

            if (p[i].isEmpty()){
                m++;
                continue;
            }

            if (hashtable.search(new Word(p[i])) == -1) {
                System.out.println(original.replaceAll("\\?",
                        "").replaceAll("\\!", "").replaceAll("\\.",
                        "").replaceAll("\\,", ""));
            } else {
                m++;
            }

        }

        if (m == p.length)
            System.out.println("Bravo");
    }
}
