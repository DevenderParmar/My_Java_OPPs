public class StringBufferExample {
    public static void main(String[] args) {

        StringBuffer sb = new StringBuffer("rohit");

        String a = new String("class");
        String b = new String("class");

        System.out.println(sb.append(" parmar"));

        System.out.println(sb.insert(0, "Devender "));
        System.out.println(sb.replace(0,1, "d"));
    }
}
