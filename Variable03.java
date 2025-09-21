public class Variable03 {
    public static void main(String[] args) {
        int bil_1 = 13;
        int bil_2 = 4;
        double bil_3 = 1.6;

        bil_1 = 23;

        System.out.println(bil_1);
        System.out.println(bil_2);
        System.out.println(bil_1 + bil_2);
        System.out.println(bil_1 + bil_3);

        int hasil= 0;
        hasil = bil_1 / bil_2;
        System.out.println(hasil);

        hasil = ++bil_2;
        System.out.println(++bil_2); // 4 -> 5
        System.out.println(--bil_1); // 23 -> 22

        System.out.println(bil_1 + "+" + bil_2 + "=" + hasil);


        System.out.println(bil_2);
        System.out.println(bil_1);



    }
}
