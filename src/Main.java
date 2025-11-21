import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        Obchod obchod = new Obchod();

        Thread vlaknoA = new Thread(()->{
            for (int i = 1; i <= 5; i++) {
                obchod.nakup((int) (Math.random() * (10-1) + 1));
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });

        Thread vlaknoB = new Thread(()->{
            for (int i = 1; i <= 5; i++) {
                obchod.dopln((int) (Math.random() * (15-5) + 5));
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {}
            }
        });

        Thread vlaknoC = new Thread(()->{
            System.err.println("\nKolik chcete přidat položek?");
            int pridat = sc.nextInt();
            sc.nextLine();

            if (pridat > 0){
                obchod.dopln(pridat);
            }

            System.out.println("\nKolik chcete odebrat položek?");
            int odebrat = sc.nextInt();
            sc.nextLine();

            if (odebrat > 0){
                obchod.nakup(odebrat);
            }
        });



        vlaknoA.start();
        vlaknoB.start();
        vlaknoC.start();

        try {
            vlaknoA.join();
            vlaknoB.join();
            vlaknoC.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        System.out.println("\nPočet položek na skladu: " + obchod.getPocetPolozek());
    }
}