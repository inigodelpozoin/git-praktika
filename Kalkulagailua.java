public class Kalkulagailua {
    public int batu(int a, int b) {
        return a + b;
    }

    // Bi zenbaki kentzeko metodoa
    public int kendu(int a, int b) {
        return a - b;
    }

    public static void main(String[] args) {
        Kalkulagailua k = new Kalkulagailua();
        System.out.println("Kenketa (10 - 4): " + k.kendu(10, 4));
    }
}