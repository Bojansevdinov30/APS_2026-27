package dadeniVezbi.courses2026_27.Hashing;
/*На влез во оваа задача ќе ви бидат дадени редови како следниот формат:
Ime Prezime budzhet ip_adresa vreme grad cena
Пример
Jovan Todorov 1000 10.73.112.200 15:30 Bitola 760
Кое што значи дека лицето со Име и Презиме Jovan Todorov, има буџет од 1000 денари, има IP адреса со мрежа 10.73.112 и домаќин (host number) 200, и се приклучил во 15:30 часот за да купи билет кон Bitola кој што чини 760 денари.

Ќе ви бидат дадени N такви редови, по што ќе следи празен ред па уште M редови од истиот формат, кои ќе ги користиме за тестирање.

Од редот за тестирање треба да ја извадите IP адресата на мрежата и потоа да го одговорите следното прашање со оваа мрежа:
Од сите N лица на влез, кои што се поврзуваат со истата мрежа (од било кој домаќин во мрежата)
колку од нив имале доволно буџет за да го купат билетот; и
од овие, кој од нив платил најголем износ.
(погледнете го тест примерот!)

(доколку има повеќе со ист најголем износ тогаш кој е првиот таков во влезот?) (секогаш ќе постои барем еден таков)

Ова ќе треба да го направите за сите M редови за тестирање!

Препорака, користете OBHT и/или CBHT.*/

import java.util.HashMap;
import java.util.Scanner;

public class NamesAndIPAddresses4 {

    static class Person {
        String name;
        String surname;
        int budget;
        String ip;
        int price;

        public Person(String name, String surname, int budget,
                      String ip, int price) {
            this.name = name;
            this.surname = surname;
            this.budget = budget;
            this.ip = ip;
            this.price = price;
        }
    }

    static class NetworkStats {
        int count;
        Person highestSpender;

        public NetworkStats(Person p) {
            count = 1;
            highestSpender = p;
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HashMap<String, NetworkStats> map = new HashMap<>();

        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {

            String name = sc.next();
            String surname = sc.next();
            int budget = sc.nextInt();
            String ip = sc.next();
            String time = sc.next();
            String city = sc.next();
            int price = sc.nextInt();

            // Extract the network (first three IP components)
            String network = ip.substring(0, ip.lastIndexOf('.'));

            // Only consider people who can afford the ticket
            if (budget >= price) {

                Person p = new Person(name, surname, budget, ip, price);

                if (!map.containsKey(network)) {
                    map.put(network, new NetworkStats(p));

                } else {
                    NetworkStats stats = map.get(network);

                    stats.count++;

                    // Update the highest spender
                    if (price > stats.highestSpender.price) {
                        stats.highestSpender = p;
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

            String network = ip.substring(0, ip.lastIndexOf('.'));

            NetworkStats stats = map.get(network);

            System.out.println("IP network: " + network
                    + " has the following number of users:");
            System.out.println(stats.count);

            System.out.println("The user who spent the most from that network is:");

            Person winner = stats.highestSpender;

            System.out.println(winner.name + " " + winner.surname
                    + " with salary " + winner.budget
                    + " from address " + winner.ip
                    + " who spent " + winner.price);
            System.out.println();
        }

        sc.close();
    }
}

