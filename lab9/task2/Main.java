public class Main {
    public static void main(String[] args) throws InterruptedException {
        RingBuffer buffer1 = new RingBuffer(20);
        RingBuffer buffer2 = new RingBuffer(20);
        for (int i = 1; i <= 5; i++) {
            int id = i;
            Thread producer = new Thread(() -> {
                int counter = 0;
                while (true) {
                    try {
                        String msg = "Потiк №" + id + " згенерував повiдомлення " + counter++;
                        buffer1.put(msg);
                    } catch (InterruptedException e) {
                        return;
                    }
                }
            });
            producer.setDaemon(true);
            producer.start();        }
        for (int i = 1; i <= 2; i++) {
            int id = i;
            Thread translator = new Thread(() -> {
                while (true) {
                    try {
                        String original = buffer1.take();
                        String msg = "Потiк №" + id + " переклав повiдомлення: " + original;
                        buffer2.put(msg);
                    } catch (InterruptedException e) {
                        return;
                    }
                }
            });
            translator.setDaemon(true);
            translator.start();
        }
        for (int i = 1; i <= 100; i++) {
            String msg = buffer2.take();
            System.out.println(i + ") " + msg);
        }

        System.out.println("\nГотово! Прочитано 100 повiдомлень.");
        System.out.println("Демон-потоки завершуються автоматично.");
    }
}

