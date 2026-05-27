class Mythread extends Thread
{
    public void run()
    {
        System.out.println("no-arg run");
    }
    public void run(int i)
    {
        System.out.println("int-arg run");
    }
}
class Thread
{
    public static void main(String[] args)
    {
        MyThread t=new MyThread();
        t.start();
    }
}