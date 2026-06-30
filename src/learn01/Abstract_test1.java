package learn01;
/*
抽象类练习
 */
public abstract class Abstract_test1 {
    private int one;

    public int getOne() {
        return one;
    }

    public void setOne(int one) {
        this.one = one;
    }

    public String getTwo() {
        return two;
    }

    public void setTwo(String two) {
        this.two = two;
    }

    private String two;

    public final void getMassage(){
//        setMassage(3);
        System.out.println(this.one);
        System.out.println(this.two);
    }

    public abstract void setTwo();

    private void setMassage(int massge){
        this.one = massge;
    }
}
