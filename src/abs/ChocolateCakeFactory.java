package abs;

public class ChocolateCakeFactory implements CakeFactory{
    public Cake makeCake(){
        return new ChocolateCake();
    }
    public CakeBakingExpert makeBakingExpert(){
        return new Cook();
    }
}
