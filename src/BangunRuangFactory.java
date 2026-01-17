public class BangunRuangFactory {

    public BangunRuang getBangunRuang(String namaBangunRuang) {

        if (namaBangunRuang == null) {
            return null;
        }

        if (namaBangunRuang.equalsIgnoreCase("KUBUS")) {
            return new Kubus();
        } 
        else if (namaBangunRuang.equalsIgnoreCase("BALOK")) {
            return new Balok();
        }

        return null;
    }
}
