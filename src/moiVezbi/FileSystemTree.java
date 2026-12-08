package moiVezbi;
import dataStructures.SLLTree;

import java.util.*;
import java.io.*;

class Directory {
    String name;
    long totalSize;

    Directory(String name) {
        this.name = name;
        this.totalSize = 0;
    }
}

class Result {
    String path;
    long size;

    Result(String path, long size) {
        this.path = path;
        this.size = size;
    }
}

public class FileSystemTree {

    static SLLTree<Directory> tree = new SLLTree<>();

    // Find a child directory by name
    static SLLTree.SLLNode<Directory> findChild(
            SLLTree.SLLNode<Directory> parent, String name) {

        SLLTree.SLLNode<Directory> tmp = parent.getFirstChild();

        while (tmp != null) {
            if (tmp.getElement().name.equals(name)) {
                return tmp;
            }

            tmp = tmp.getSibling();
        }

        return null;
    }

    // Process one file
    static void addFile(long size, String path) {

        String[] parts = path.split("\\\\");

        SLLTree.SLLNode<Directory> current = tree.getRoot();

        for (int i = 0; i < parts.length - 1; i++) {

            String name = parts[i];

            // Check whether this directory already exists
            SLLTree.SLLNode<Directory> child =
                    findChild(current, name);

            // If it doesn't exist, create it
            if (child == null) {
                child = (SLLTree.SLLNode<Directory>)
                        tree.addChild(current, new Directory(name));
            }

            current = child;

            // Every ancestor receives the file size
            current.getElement().totalSize += size;
        }
    }

    // Collect all directories and their full paths
    static void collect(
            SLLTree.SLLNode<Directory> parent,
            String parentPath,
            ArrayList<Result> results) {

        SLLTree.SLLNode<Directory> child = parent.getFirstChild();

        while (child != null) {

            String name = child.getElement().name;

            String currentPath;

            if (parentPath.isEmpty()) {
                // Drive root, e.g. C:\
                currentPath = name + "\\";
            } else {
                currentPath = parentPath + "\\" + name;
            }

            results.add(new Result(
                    currentPath,
                    child.getElement().totalSize
            ));

            collect(child, currentPath, results);

            child = child.getSibling();
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        // Create a virtual root
        tree.makeRoot(new Directory("ROOT"));

        for (int i = 0; i < n; i++) {

            long size = sc.nextLong();
            String path = sc.next();

            addFile(size, path);
        }

        // Collect results
        ArrayList<Result> results = new ArrayList<>();

        collect(tree.getRoot(), "", results);

        // Sort lexicographically by full path
        results.sort(Comparator.comparing(r -> r.path));

        // Print
        for (Result r : results) {
            System.out.println(r.path + " = " + r.size);
        }

        sc.close();
    }
}