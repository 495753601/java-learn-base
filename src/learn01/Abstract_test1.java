package learn01;
/*
抽象类练习
 */
public abstract class Abstract_test1 {
    private int one;

    public final void getMassage(){
        setMassage(3);
        System.out.println(this.one);
    }

    private void setMassage(int massge){
        this.one = massge;
    }
}
