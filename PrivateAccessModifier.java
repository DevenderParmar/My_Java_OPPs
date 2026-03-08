public class PrivateAccessModifier {

    private int result;

    public int getResult(){
        return result;
    }
    public void sestResult(int result)
    {
        this.result = result;
    }
    public static void main(String[] args) {
        PrivateAccessModifier p1 = new PrivateAccessModifier();
        p1.putgetandsetresult();
    }
    public void putgetandsetresult()
    {
        PrivateAccessModifier p = new PrivateAccessModifier();
        p.sestResult(200);
        int a = p.getResult();
        System.out.println(a);
    }
}
