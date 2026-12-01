package labs.Lab6;
/*Дадени се повеќе GPGPU кластери, секој со одреден број графички процесори (GPUs). Секој кластер има единствено име, а секој GPU има идентификатор што е единствен во рамките на неговиот кластер. За секој GPU се добиваат мерења на тековно зафатената VRAM меморија. Потоа е даден каталог со вкупниот VRAM капацитет на секој GPU во секој кластер. Сите количини на меморија се цели броеви изразени во GB.

Потребно е да се зачува последното мерење за секој GPU и да се одговорат M барања од системскиот администратор. Ако барањето содржи само име на кластер, да се испечати вкупната слободна VRAM меморија на сите GPUs во тој кластер, во обликот cluster totalFreeVram. Ако барањето содржи име на кластер и идентификатор на GPU, да се испечати слободната VRAM меморија само за тој GPU, во обликот cluster gpu freeVram. Секој одговор се печати во нов ред, според редоследот на барањата.

Сите кластери и GPUs наведени во мерењата и барањата постојат во каталогот. За секој GPU од каталогот има барем едно мерење, а неговата зафатена меморија е во интервалот [0, вкупен капацитет]. Во каталогот секој GPU во одреден кластер се појавува точно еднаш.

Последно мерење: Мерењата пристигнуваат по ред и можат да се однесуваат на ист GPU во ист кластер повеќе пати. Новото мерење ја заменува претходната вредност за тој GPU во тој кластер. Зафатената меморија не се собира низ мерењата. Каталогот и барањата се задаваат по сите мерења.

Слободна меморија: Слободната VRAM меморија на еден GPU е разликата меѓу неговиот капацитет од каталогот и зафатената меморија од последното мерење. Вкупната слободна меморија на кластер е збирот на слободната меморија на сите негови GPUs.

Влез: Во првиот ред е даден бројот N на мерења. Во следните N редови е дадено по едно мерење од обликот cluster gpu occupiedVram. Потоа е даден бројот K на записи во каталогот, по кој следуваат K редови од обликот cluster gpu capacity. На крај е даден бројот M на барања, по кој следуваат M редови, секој со cluster или cluster gpu. Броевите N, K и M се позитивни. Имињата на кластерите и идентификаторите на GPUs не содржат празни места.

Излез: За секое барање да се испечати по еден ред. За барање за цел кластер, редот е од обликот cluster totalFreeVram. За барање за конкретен GPU, редот е од обликот cluster gpu freeVram.

*/

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.Scanner;



public class MyLab1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        HashMap<String, HashMap<String, Integer>> readings = new HashMap<>();
        HashMap<String, HashMap<String, Integer>> catalog = new HashMap<>();

        for (int i = 0; i < n; i++) {
            String cluster = sc.next();
            String gpu = sc.next();
            int occupied = sc.nextInt();
            readings.putIfAbsent(cluster, new HashMap<>());
            readings.get(cluster).put(gpu, occupied);
        }

        int k = sc.nextInt();

        for (int i = 0; i < k; i++) {
            String cluster = sc.next();
            String gpu = sc.next();
            int capacity = sc.nextInt();
            catalog.putIfAbsent(cluster, new HashMap<>());
            catalog.get(cluster).put(gpu, capacity);
        }

        int m = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < m; i++) {
            String line = sc.nextLine();
            String[] parts = line.split(" ");

            String cluster = parts[0];

            if(parts.length == 1){
                int total = 0;
                for(String gpu : catalog.get(cluster).keySet()){
                    total += catalog.get(cluster).get(gpu) - readings.get(cluster).get(gpu);
                }

                System.out.println(cluster + " " + total);
            }else{
                String gpu = parts[1];
                int total = catalog.get(cluster).get(gpu) - readings.get(cluster).get(gpu);
                System.out.println(cluster + " " + gpu + " " + total);
            }
        }


    }



}


/*
public class MyLab1 {

    public static class GPU {
        String gpu;
        int occupiedVram;
        int capacity;

        public GPU(String gpu, int occupiedVram) {
            this.gpu = gpu;
            this.occupiedVram = occupiedVram;
            this.capacity = -1;
        }

        @Override
        public boolean equals(Object o) {
            if (o == null || getClass() != o.getClass()) return false;
            GPU gpu1 = (GPU) o;
            return occupiedVram == gpu1.occupiedVram && capacity == gpu1.capacity && Objects.equals(gpu, gpu1.gpu);
        }

        @Override
        public int hashCode() {
            return Objects.hash(gpu, occupiedVram, capacity);
        }

        public String getGpu() {
            return gpu;
        }

        public void setGpu(String gpu) {
            this.gpu = gpu;
        }

        public int getOccupiedVram() {
            return occupiedVram;
        }

        public void setOccupiedVram(int occupiedVram) {
            this.occupiedVram = occupiedVram;
        }

        public int getCapacity() {
            return capacity;
        }

        public void setCapacity(int capacity) {
            this.capacity = capacity;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); // merenja

        HashMap<String, ArrayList<GPU>> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            String cluster = sc.next();
            String gpu = sc.next();
            int occupiedVram = sc.nextInt();
            GPU gpu1 = new GPU(gpu, occupiedVram);
            map.putIfAbsent(cluster, new ArrayList<>());
            GPU[] list = map.get(cluster).toArray(new GPU[0]);
            boolean found = false;
            for (int j = 0; j < list.length; j++) {
                if (list[j].getGpu().equals(gpu1.getGpu())) {
                    list[j].setOccupiedVram(occupiedVram);
                    found = true;
                }
            }
            if (!found) {
                map.get(cluster).add(gpu1);
            }
        }

        int k = sc.nextInt(); // katalog zapisi

        for (int i = 0; i < k; i++) {
            String cluster = sc.next();
            String gpu = sc.next();
            int capacity = sc.nextInt();
            GPU[] list = map.get(cluster).toArray(new GPU[0]);
            for (int j = 0; j < list.length; j++) {
                if (list[j].getGpu().equals(gpu)) {
                    list[j].setCapacity(capacity);
                }
            }
        }

        int m = sc.nextInt(); // baranja
        sc.nextLine();

        for (int i = 0; i < m; i++) {
            String line = sc.nextLine();
            String[] parts = line.split(" ");
            if (parts.length == 1) {
                String cluster = parts[0];
                int sum = 0;
                GPU[] list = map.get(cluster).toArray(new GPU[0]);
                for (int j = 0; j < list.length; j++) {
                    sum += (list[j].getCapacity() - list[j].getOccupiedVram());
                }
                System.out.println(cluster + " " + sum);
            } else {
                String cluster = parts[0];
                String gpu = parts[1];
                GPU[] list = map.get(cluster).toArray(new GPU[0]);
                for (int j = 0; j < list.length; j++) {
                    if (list[j].getGpu().equals(gpu)) {
                        System.out.println(cluster + " " + gpu + " " + (list[j].getCapacity() - list[j].getOccupiedVram()));
                    }
                }
            }
        }


    }


}*/
