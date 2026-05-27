class Mythread extends Thread
{
    public void Start()
    {
        System.out.println("Start method");
    }
    public void run()
    {
        System.out.println("run method");
    }
}
class test1
 {
    public static void main(String[] args) {
        MyThread t=new MyThread();
        t.Start();
        System.out.println();
    }
}
