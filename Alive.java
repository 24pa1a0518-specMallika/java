public class Alive {
    public static void main(String[] args) throws InterruptedException{
        Thread t=new Thread(()->{
            try{
                Thread.sleep(1000);
                System.out.println("worker done");
            }catch(InterruptedException e){}
        });
        System.err.println("before start alive?" +t.isAlive());
        t.start();
        System.out.println("after start alive?" +t.isAlive());
        System.out.println("main waiting for worker");
        t.join();
        System.out.println("after join alive?" +t.isAlive());
    }
}
