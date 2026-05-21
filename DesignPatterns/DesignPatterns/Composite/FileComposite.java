package DesignPatterns.Composite;

import java.util.ArrayList;
import java.util.List;

// Base interface for file and folders
interface FileSytemItem {
    void ls(int indent);

    void openAll(int indent);

    int getSize();

    FileSytemItem cd(String name);

    String getName();

    boolean isFolder();
}

// Leaf: File
class File implements FileSytemItem {
    private String name;
    private int size;

    public File(String name, int size) {
        this.name = name;
        this.size = size;
    }

    @Override
    public FileSytemItem cd(String name) {
        return null;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getSize() {
        return size;

    }

    @Override
    public boolean isFolder() {
        return false;
    }

    @Override
    public void ls(int indent) {
        String indentSpaces = " ".repeat(indent);
        System.out.println(indentSpaces + name);

    }

    @Override
    public void openAll(int indent) {
        String indentSpaces = " ".repeat(indent);
        System.out.println(indentSpaces + name);
    }

}

// Composite class
class Folder implements FileSytemItem {
    private String name;
    private List<FileSytemItem> childrens;

    public Folder(String name) {
        this.name = name;
        this.childrens = new ArrayList<>();
    }

    public void add(FileSytemItem item) {
        childrens.add(item);
    }

    @Override
    public FileSytemItem cd(String target) {
        for (FileSytemItem children : childrens) {
            if (children.isFolder() && children.getName().equals(target)) {
                return children;
            }
        }

        return null;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getSize() {
        int total = 0;

        for (FileSytemItem child : childrens) {
            total += child.getSize();
        }

        return total;
    }

    @Override
    public boolean isFolder() {
        return true;
    }

    @Override
    public void ls(int indent) {
        String indentSpaces = " ".repeat(indent);
        for (FileSytemItem children : childrens) {
            if (children.isFolder()) {
                System.out.println(indentSpaces + "+ " + children.getName());
            } else {
                System.out.println(indentSpaces + children.getName());
            }
        }

    }

    @Override
    public void openAll(int indent) {
        String indentSpaces = " ".repeat(indent);
        System.out.println(indentSpaces + "+ " + name);
        for (FileSytemItem children : childrens) {
            children.openAll(indent + 4);
        }

    }

}

public class FileComposite {
    public static void main(String[] args) {
        // Build file system
        Folder root = new Folder("root");
        root.add(new File("file1.text", 1));
        root.add(new File("file2.text", 2));

        Folder docs = new Folder("docs");
        docs.add(new File("resume.text", 3));
        docs.add(new File("notes.text", 4));
        root.add(docs);

        Folder images = new Folder("images");
        images.add(new File("photo.jpg", 1));
        root.add(images);

        root.ls(0);
        docs.ls(0);
        images.ls(0);

        root.openAll(0);

        FileSytemItem cwd = root.cd("docs");
        if(cwd != null){
            cwd.ls(0);
        } else {
            System.out.println("\nCould not cd into docs\n");
        }

         System.out.println(root.getSize());
    }
}
