package dadeniVezbi.courses2026_27.Hashing;

import dataStructures.CBHT;

import java.util.Objects;
import java.util.Scanner;

/*Во оваа задача ќе работите со два објекти „Вработени“ и „Проекти“.

Еден вработен е дефиниран со 2 вредности: Име (String), Возраст (цел број).

Еден проект е дефиниран со 2 вредности: Работно Време (цел број), Плата по час (цел број).

За даден проект вкупната плата се пресметува како производ на работното време и платата по час.

Вработените ќе добиваат понудени проекти, и треба да го изберат проектот од кој ќе добијат најголема плата (доколку имаат избор од повеќе проекти со иста најголема плата, тогаш првиот таков).

Ваша задача ќе биде да им помогнете на вработените со тоа што ќе искористите CBHT со 10 кофички каде што за секој вработен ќе ја чувате неговата најдобра понуда.

За хеш функција користете производ од возраста на вработениот и ASCII вредноста на првата буква од името на вработениот.

Влез:
Во првиот ред е даден еден цел број N кој го означува бројот на понуди. Потоа во следните N редови се дадени по 4 вредности, информациите за понудите, името и возраста на вработениот и работното време и платата од час на проектот соодветно:

N
name_1 age_1 time_1 rate_1
name_2 age_2 time_2 rate_2
...
name_N age_N time_N rate_N
Излез:

Отпечатете ја целата табела (со готовиот toString метод).

Секој вработен да се печати во формат "<name, age>" каде на местото на name и age треба да стои името и возраста на вработениот соодветно (имплементирајте го ова во toString метод)

Секој проект да се печати во формат "<time, rate>" каде на местото на time и rate треба да стои работното време и платата по час на проектот соодветно (имплементирајте го ова во toString метод)*/
public class EmployeesAndProjects {

    public static class Employee implements Comparable<Employee> {
        String name;
        int age;

        @Override
        public boolean equals(Object o) {
            if (o == null || getClass() != o.getClass()) return false;
            Employee employee = (Employee) o;
            return age == employee.age && Objects.equals(name, employee.name);
        }

        @Override
        public int hashCode() {
            return name.charAt(0) * age;
        }

        public Employee(String name, int age) {
            this.name = name;
            this.age = age;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public int getAge() {
            return age;
        }

        public void setAge(int age) {
            this.age = age;
        }

        @Override
        public String toString() {
            return "<" + name + ", " + age + ">";
        }

        @Override
        public int compareTo(Employee o) {
            if(this.age < o.age) return -1;
            else if(this.age > o.age) return 1;
            else return 0;
        }
    }

    public static class Project{
        int time;
        int rate;

        public Project(int time, int rate) {
            this.time = time;
            this.rate = rate;
        }

        @Override
        public String toString() {
            return "<" + time + ", " + rate + ">";
        }

        public int getTime() {
            return time;
        }

        public void setTime(int time) {
            this.time = time;
        }

        public int getRate() {
            return rate;
        }

        public void setRate(int rate) {
            this.rate = rate;
        }

        public int pay(){
            return time * rate;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        CBHT<Employee, Project> map = new CBHT<Employee, Project>(10);

        for (int i = 0; i < n; i++) {
            String name = sc.next();
            int age = sc.nextInt();
            int time = sc.nextInt();
            int rate = sc.nextInt();
            Employee employee = new Employee(name, age);
            Project project = new Project(time, rate);
            if(map.search(employee) == null){
                map.insert(employee,project);
            }else{
                if(map.search(employee).getElement().getValue().pay() < project.pay()){
                    map.insert(employee,project);
                }
            }
        }

        System.out.println(map.toString());

    }
}
