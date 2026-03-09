public class StringExample {
    public static void main(String[] args) {
        String s = "hello java world";
        String s1 = "HELLO JAVA WORLD";
        String s2 = new String("hi");
        String s3 =  new String("hi");

         s = s.concat("world2");
         System.out.println(s);

         System.out.println("THe lenght of string is = "+ s.length());
        s = s.trim();
        System.out.println(s);
        System.out.println(s.toUpperCase());
        System.out.println(s1.toLowerCase());
        System.out.println(s.charAt(0));
        System.out.println(s.codePointAt(7));
        System.out.println(s.compareTo(s1));
        System.out.println(s2.compareTo(s3));
        System.out.println(s2 == s3);
        System.out.println(s2.equals(s3));
        System.out.println(s.indent(6));
        System.out.println(s.indent(-2));
    }
}
