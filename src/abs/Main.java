package abs;

public class Main {
    public static void main(String[] args) {
        CakeFactory chocolateFactory = new ChocolateCakeFactory();
        Cake chocolateCake = chocolateFactory.makeCake();
        chocolateCake.getBake();
    }
}

