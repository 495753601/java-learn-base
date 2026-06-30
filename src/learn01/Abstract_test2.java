package learn01;

public class Abstract_test2 extends Abstract_test1{

    public Abstract_test2() {
    }

    public Abstract_test2(int one) {
        super.setOne(one);
    }

    @Override
    public void setTwo() {
        super.setTwo("你好");
    }

}
