package moiVezbi;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;
import java.util.Scanner;

public class hashPrvaVezba {

    public static class File{
        String file;
        String content;

        @Override
        public boolean equals(Object o) {
            if (o == null || getClass() != o.getClass()) return false;
            File file1 = (File) o;
            return Objects.equals(file, file1.file) && Objects.equals(content, file1.content);
        }

        @Override
        public int hashCode() {
            return Objects.hash(file, content);
        }

        public File(String file, String content) {
            this.file = file;
            this.content = content;
        }

        public String getFile() {
            return file;
        }

        public void setFile(String file) {
            this.file = file;
        }

        public String getContent() {
            return content;
        }

        public void setContent(String content) {
            this.content = content;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n  = sc.nextInt();
        sc.nextLine();

        HashMap<String, ArrayList<File>> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            String path = sc.next();
            String file = sc.next();
            String content = sc.next();
            File file1 = new File(file, content);
            map.putIfAbsent(path, new ArrayList<>());
            map.get(path).add(file1);
        }

        int m  = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < m; i++) {
            String command = sc.next();
            String path = sc.next();
            String file = sc.next();
            String content = sc.next();
            File file1 = new File(file, content);

            if(command.equals("add")){
                map.putIfAbsent(path, new ArrayList<>());
                map.get(path).add(file1);
            }
            if(command.equals("delete")){
                map.get(path).remove(file1);
                if(map.get(path).isEmpty()){
                    map.remove(path);
                }
            }
            if(command.equals("find")){
                if(!map.get(path).contains(file1)){
                    System.out.println("False");
                }else{
                    System.out.println("True");
                }
            }
        }

        String content = sc.next();
        for(String key : map.keySet()){
            for (int i = 0; i < map.get(key).toArray().length; i++) {
                File file = (File) map.get(key).toArray()[i];
                if(file.getContent().equals(content)){
                    System.out.println(key + " " +  file.getFile());
                }
            }
        }


    }

}
