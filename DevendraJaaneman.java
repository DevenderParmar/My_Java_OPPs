import java.util.*;
class student2 implements Comparable<student2>{
    String name;
    student2(String name){
        this.name=name;
    }
    @Override
    public int compareTo(student2 o) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'compareTo'");
    }
}

public class DevendraJaaneman {
    public static void main(String[] args) { 
        List<student2> l = new ArrayList<>();
        l.add(new student2("om"));
        l.add(new student2("jai"));
        l.add(new student2("jagdish"));
        Collections.sort(l);
    }
}