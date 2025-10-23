public class BaaaArray {
    public static void main(String[] args) {
        String[] Hewan = {"Domba", "Kambing", "Sapi", "Unta", "Ayam"};
        System.out.println("lebih Dari 4 Huruf: ");
        for (int i = 0; i < Hewan.length; i++) {
            if (Hewan[i].length() > 4) {
                System.out.println(Hewan[i]);
            }
        }
    }
}

