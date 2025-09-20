package abs;

public class Main {
    public static void main(String[] args){
        CakeFactory ChocolateFactory = new ChocolateCakeFactory();
        Cake ChocolateCake = ChocolateFactory.makeCake();
        CakeBakingExpert ChocolateExpert = ChocolateFactory.makeBakingExpert();

        ChocolateCake.getBake();
        ChocolateExpert.getBake();

        CakeFactory VanilFactory = new VanilCakeFactory();
        Cake VanilCake = VanilFactory.makeCake();
        CakeBakingExpert VanilExpert = VanilFactory.makeBakingExpert();

        VanilCake.getBake();
        VanilExpert.getBake();

    }
}
