package dadeniVezbi.courses2026_27.Hashing;

import java.util.HashMap;
import java.util.Scanner;

/*На влез во оваа задача ќе ви бидат дадени редови како следниот формат:
Ime Prezime budzhet ip_adresa vreme grad cena
Пример
Jovan Todorov 1000 10.73.112.200 15:30 Bitola 760
Кое што значи дека лицето со Име и Презиме Jovan Todorov, има буџет од 1000 денари, има IP адреса со мрежа 10.73.112 и домаќин (host number) 200, и се приклучил во 15:30 часот за да купи билет кон Bitola кој што чини 760 денари.

Ќе ви бидат дадени N такви редови, по што ќе следи празен ред па уште M редови од истиот формат, кои ќе ги користиме за тестирање.

Од редот за тестирање треба да го извадите градот и потоа да го одговорите следното прашање со овој град:

Од сите N лица на влез, кои купуваат билет за до истиот град
колку од нив имале доволно буџет за да го купат билетот; и
од овие, кој од нив платил најголем износ?

(погледнете го тест примерот!)

(доколку има повеќе со ист најголем износ тогаш кој е првиот таков во влезот?) (секогаш ќе постои барем еден таков)


Ова ќе треба да го направите за сите M редови за тестирање!
25
Marko Stankovic    1200       192.168.0.10     10:45  Skopje     1500
Ana Petrovska      800        192.168.0.20     15:00  Bitola     760
Stefan Jovanovic   1500       192.168.0.30     11:30  Ohrid      1100
Elena Pavlova      600        192.168.0.40     14:15  Tetovo     750
Ivan Mitrevski     1300       192.168.0.50     16:45  Veles      900
Mila Nikolova      900        10.0.1.10        10:00  Skopje     700
Kristina Ristevska 500        10.0.1.20        15:30  Bitola     1200
Darko Nikolic      1500       10.0.1.30        12:00  Ohrid      1500
Marija Filipova    850        10.0.1.40        17:45  Tetovo     600
Aleksandar Kosta   1000       10.0.1.50        13:15  Veles      1400
Petar Jovanovski   2000       172.16.5.10      08:45  Skopje     1000
Ivana Velickova    800        172.16.5.20      14:45  Bitola     700
Dejan Stojanov     900        172.16.5.30      13:30  Ohrid      1300
Tamara Ilijevska   1500       172.16.5.40      16:00  Tetovo     1700
Filip Atanasov     2100       172.16.5.50      09:00  Veles      2050
Simona Milanova    600        192.168.2.10     15:00  Skopje     650
Aleksandra Petrova 1200       192.168.2.20     14:30  Bitola     800
Goran Kostadinov   850        192.168.2.30     11:15  Ohrid      700
Maja Georgieva     1600       192.168.2.40     18:00  Tetovo     1200
Nikola Nikolovski  1400       192.168.2.50     08:30  Veles      1450
Lazar Angelov      700        10.1.2.10         09:45  Skopje     1200
Milena Stojanovska 1300       10.1.2.20         16:30  Bitola     900
Aleksandar Dimeski 800        10.1.2.30         11:15  Ohrid      850
Katerina Trajkoska 1500       10.1.2.40         14:45  Tetovo     1400
Viktor Pejkovski   950        10.1.2.50         13:00  Veles      800

5
Marko Stankovic    1200       192.168.0.10     10:45  Skopje     1500
Kristina Ristevska 500        10.0.1.20        15:30  Bitola     1200
Dejan Stojanov     900        172.16.5.30      13:30  Ohrid      1300
Maja Georgieva     1600       192.168.2.40     18:00  Tetovo     1200
Viktor Pejkovski   950        10.1.2.50         13:00  Veles      800  */
public class NamesAndIPAddresses {

    static class Person {
        String name;
        String surname;
        int budget;
        String ip;
        String time;
        String city;
        int price;

        public Person(String name, String surname, int budget,
                      String ip, String time, String city, int price) {
            this.name = name;
            this.surname = surname;
            this.budget = budget;
            this.ip = ip;
            this.time = time;
            this.city = city;
            this.price = price;
        }
    }

    static class CityStats {
        int count;
        Person bestPerson;

        public CityStats(Person p) {
            count = 1;
            bestPerson = p;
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

            if (budget >= price) {

                Person p = new Person(name, surname, budget,
                        ip, time, city, price);

                if (!map.containsKey(city)) {
                    map.put(city, new CityStats(p));
                } else {
                    CityStats stats = map.get(city);

                    stats.count++;

                    if (price > stats.bestPerson.price) {
                        stats.bestPerson = p;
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

            System.out.println("The user who spent the most purchasing for that city is:");

            Person winner = stats.bestPerson;

            System.out.println(winner.name + " " + winner.surname
                    + " with salary " + winner.budget
                    + " from address " + winner.ip
                    + " who spent " + winner.price);
            System.out.println();
        }

        sc.close();
    }
}