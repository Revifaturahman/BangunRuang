public class BangunRuangFactoryDemo {

    public static void main(String[] args) {

        BangunRuangFactory factory = new BangunRuangFactory();

        BangunRuang kubus = factory.getBangunRuang("KUBUS");
        BangunRuang balok = factory.getBangunRuang("BALOK");

        // casting supaya bisa set ukuran
        ((Kubus) kubus).setSisi(5);
        ((Balok) balok).setPanjang(10);
        ((Balok) balok).setLebar(4);
        ((Balok) balok).setTinggi(3);

        kubus.gambarBangun();
        balok.gambarBangun();
    }
}
