//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Thread t=new Thread(()->{Logger.getInstance();});
        Thread t1=new Thread(()->{Logger.getInstance();});

        t.start();
        t1.start();


    }
}