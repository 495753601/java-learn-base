package learn01;

public class Outer_class {

    //成员内部类
    public class Instanceinnerclass1 {


        public Instanceinnerclass1() {
            System.out.println("Instanceinnerclass1实例化");
        }

        public void showMassage(){
            System.out.println("成员内部类：Instanceinnerclass1");
        }
    }
    private class Instanceinnerclass2 {}
    //静态内部类
    public static class StaticInnerClass{

        public void showMassage(){
            System.out.println("静态内部类：StaticInnerClass");
        }
    }

    //在外部类直接实例化成员内部类
//    Instanceinnerclass1 instanceinnerclass1 = new Instanceinnerclass1();
//    public Instanceinnerclass1 getInstanceinnerclass1(){
//        return instanceinnerclass1;
//    }

    public static void main(String[] args) {

        //匿名内部类
        (new Thread() {
            public void showMassage(){
                System.out.println("匿名内部类：Thread");
            }
        }).start();
        //方法内部类
        class MethodClass {
            public void showMassage(){
                System.out.println("方法内部类：MethodClass");
            }
        }
    }
}
