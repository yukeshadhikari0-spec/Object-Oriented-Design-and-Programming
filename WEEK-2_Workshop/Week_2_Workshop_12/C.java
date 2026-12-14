package Week_2_Workshop_12;

public class C implements A, B {

    @Override
    public void show() {

        A.super.show();
        B.super.show();

    }
}