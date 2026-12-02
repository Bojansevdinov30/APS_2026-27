package dadeniVezbi.courses2026_27.Hashing;
/*На влез во оваа задача ќе ви бидат дадени редови како следниот формат:
Ime Prezime budzhet ip_adresa vreme grad cena
Пример
Jovan Todorov 1000 10.73.112.200 15:30 Bitola 760
Кое што значи дека лицето со Име и Презиме Jovan Todorov, има буџет од 1000 денари, има IP адреса со мрежа 10.73.112 и домаќин (host number) 200, и се приклучил во 15:30 часот за да купи билет кон Bitola кој што чини 760 денари.

Ќе ви бидат дадени N такви редови, по што ќе следи празен ред па уште M редови од истиот формат, кои ќе ги користиме за тестирање.

Од редот за тестирање треба да го извадите градот и потоа да го одговорите следното прашање со овој град:

Од сите N лица на влез, кои купуваат билет за до истиот град
колку од нив се вклучиле подоцна од 11:59; и
од овие, кој од нив се вклучил најрано?

(погледнете го тест примерот!)

(доколку има повеќе со исто најмало време тогаш кој е првиот таков во влезот?) (секогаш ќе постои барем еден таков)


Ова ќе треба да го направите за сите M редови за тестирање!

Препорака, користете OBHT и/или CBHT.*/

import java.util.HashMap;
import java.util.Scanner;

public class NamesAndIPAddresses2 {

    static class Person {
        String name;
        String surname;
        int budget;
        String ip;
        String time;
        String city;

        public Person(String name, String surname, int budget,
                      String ip, String time, String city) {
            this.name = name;
            this.surname = surname;
            this.budget = budget;
            this.ip = ip;
            this.time = time;
            this.city = city;
        }
    }

    static class CityStats {
        int count;
        Person earliest;

        public CityStats(Person p) {
            count = 1;
            earliest = p;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashMap<String, CityStats> map = new HashMap<>();

        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

            String name = sc.next();
            String surname = sc.next();
            int budget = sc.nextInt();
            String ip = sc.next();
            String time = sc.next();
            String city = sc.next();
            int price = sc.nextInt();

            // Only people who connected after 11:59
            if (time.compareTo("11:59") > 0) {

                Person p = new Person(name, surname, budget,
                        ip, time, city);

                if (!map.containsKey(city)) {
                    map.put(city, new CityStats(p));

                } else {
                    CityStats stats = map.get(city);

                    stats.count++;

                    // Keep the earliest person
                    if (time.compareTo(stats.earliest.time) < 0) {
                        stats.earliest = p;
                    }
                }
            }
        }

        int m = sc.nextInt();

        for (int i = 0; i < m; i++) {

            String name = sc.next();
            String surname = sc.next();
            int budget = sc.nextInt();
            String ip = sc.next();
            String time = sc.next();
            String city = sc.next();
            int price = sc.nextInt();

            CityStats stats = map.get(city);

            System.out.println("City: " + city + " has the following number of customers:");
            System.out.println(stats.count);

            System.out.println("The user who logged on earliest after noon from that city is:");

            Person winner = stats.earliest;

            System.out.println(winner.name + " " + winner.surname + " with salary " + winner.budget
                    + " from address " + winner.ip
                    + " who logged in at " + winner.time);
            System.out.println();
        }

        sc.close();
    }
}
