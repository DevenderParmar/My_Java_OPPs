public class QuesOnConstructor {

    int length;
    int breadth;

    QuesOnConstructor(int length, int breadth) {

        int anstwo = length * breadth;

        System.out.println(anstwo);

    }

    QuesOnConstructor(float length, float breadth) {

        float ans = 2 * (length + breadth);
        System.out.println(ans);
    }

    public static void main(String[] args) {
        new QuesOnConstructor(14.4f, 15.6f);
        new QuesOnConstructor(4, 5);

    }
}
