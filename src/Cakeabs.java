abstract class Cakeabs {//создаёт целые семейства объектов
    protected abstract Cake makeCake(); //only available for inheritance

    public void  takeCake(){ //The method does not return anything and is available to everyone.
        Cake cake = makeCake();
        cake.bake();
    }
}