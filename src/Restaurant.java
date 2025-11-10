public class Restaurant {
    public static void main(String[] args) {
        System.out.println("=== RESTORAN MULTITHREAD ===");

        // Membuat beberapa thread pelanggan
        OrderHandler customer1 = new OrderHandler("Reni", "Nasi Goreng");
        OrderHandler customer2 = new OrderHandler("Reyy", "Mie Ayam");
        OrderHandler customer3 = new OrderHandler("Budi", "Sate Ayam");

        // Menjalankan semua thread bersamaan
        customer1.start();
        customer2.start();
        customer3.start();

        try {
            customer1.join();
            customer2.join();
            customer3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("Semua pesanan sudah selesai!");
    }
}
