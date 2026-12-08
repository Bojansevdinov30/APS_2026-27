package dadeniVezbi.vezbi;

import java.util.HashMap;
import java.util.Objects;
import java.util.Scanner;

public class ZastapenostNaIminja {

    public static class Name {
        String name;

        public Name(String name) {
            this.name = name;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        @Override
        public boolean equals(Object o) {
            if (o == null || getClass() != o.getClass()) return false;
            Name name1 = (Name) o;
            return Objects.equals(name, name1.name);
        }

        @Override
        public int hashCode() {
            //100 * ASCII(𝑐1) + ASCII(𝑐2)
            return 100 * name.charAt(0) + name.charAt(1);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine());

        HashMap<Name, Integer> men = new HashMap<>();
        HashMap<Name, Integer> women = new HashMap<>();

        for (int i = 0; i < n; i++) {
            String line = sc.nextLine();
            String[] parts = line.split(" ");
            Name name = new Name(parts[0].toUpperCase());
            String gender = parts[1];
            if (gender.equals("M")) {
                if (!men.containsKey(name)) {
                    men.putIfAbsent(name, 1);
                } else {
                    men.put(name, men.get(name) + 1);
                }
            } else if (gender.equals("F")) {
                if (!women.containsKey(name)) {
                    women.putIfAbsent(name, 1);
                } else {
                    women.put(name, women.get(name) + 1);
                }
            }
        }

        String gender = sc.nextLine();
        Name name = new Name(sc.nextLine().toUpperCase());
        while (!Objects.equals(name.getName(), "END")) {
            if (gender.equals("M")) {
                for (Name key : men.keySet()) {
                    if (key.hashCode() == name.hashCode()) {
                        System.out.println(key.getName());
                    }
                }
                if (!men.containsKey(name)) {
                    System.out.println("No such name!");
                } else {
                    System.out.println(name.getName() + " " + men.get(name));
                }
            } else if (gender.equals("F")) {
                for (Name key : women.keySet()) {
                    if (key.hashCode() == name.hashCode()) {
                        System.out.println(key.getName());
                    }
                }
                if (!women.containsKey(name)) {
                    System.out.println("No such name!");
                } else {
                    System.out.println(name.getName() + " " + women.get(name));
                }
            }
            name = new Name(sc.nextLine().toUpperCase());
        }


    }
}
