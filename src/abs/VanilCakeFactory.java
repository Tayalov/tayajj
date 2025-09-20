package abs;

public class VanilCakeFactory implements CakeFactory{
    public Cake makeCake(){
        return new VanilCake();
    }
    public CakeBakingExpert makeBakingExpert(){
        return new Bake();
    }
}
