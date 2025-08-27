public class aku {
    public static void main(String[] args) {
        System.out.println("Hello ");
        System.out.println("World !");

        System.out.print("Hello ");
        System.out.println("World !");

        String nama = "indonesia";
        char abjad = 'a';
        int a = 6;
        double b = 6.9;

        System.out.println(nama);
        System.out.println(a);
       
        book javabook = new book();
        javabook.set(60000, 100);
        javabook.show();
    }
}

class book {
    int price;
    int pages;

    public void set(int price, int pages) {
        this.price = price;
        this.pages = pages;
    }

    public void show() {
        System.out.println("Books information");
        System.out.println("Books price: " + price);
        System.out.println("Number of pages: " + pages);
    }
}
