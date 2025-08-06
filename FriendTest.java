//Driver class
public class FriendTest {
    public static void main(String[] args) {
        //membuat object
        Friend Raihan = new Friend("Raihan", "SMP Permata Jingga", 'L', 16);
        Raihan.cetak();
        Friend Mevlana = new Friend("Mevlana", "MTsN 1 Kota Malang", 'L', 15);
        Mevlana.cetak();
        Friend Radithya = new Friend("Radithya", "SMPN 1 Krian", 'L', 15);
        Radithya.cetak();
        Friend Reza = new Friend("Reza", "SMPN 1 Tulungagung", 'L', 15);
        Reza.cetak();
        Friend Aryadasha = new Friend("Aryadasha", "SMP An Nur", 'L', 14);
        Aryadasha.cetak();

    }
}