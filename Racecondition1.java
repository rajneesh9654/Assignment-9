class Bookticket{
    int amount =1;

    synchronized void Availableticket(int number){
        System.out.println(Thread.currentThread().getName()+ "is checking ticket");

        if(amount>=number){
            System.out.println(Thread.currentThread().getName()+" is booked ticket");
            amount = amount-number;
            try{
                Thread.sleep(100);
            }catch(InterruptedException e){
                System.out.println(e);
            }

            System.out.println(Thread.currentThread().getName()+ " ticket booked successfully");
        }
        else{
            System.out.println(Thread.currentThread().getName()+ " insufficient ticket");
        }
    }
}

public class Racecondition1 {
    public static void main(String[] args) {
        Bookticket  bt = new Bookticket();

        Thread t1 = new Thread(() ->{
            bt.Availableticket(1);
        }, "customer-1");
        Thread t2 = new Thread(() ->{
            bt.Availableticket(1);
        }, "customer-2");

        t1.start();
        t2.start();

    }
}
