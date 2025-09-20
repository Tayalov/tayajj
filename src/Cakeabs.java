abstract class Cakeabs {//создаёт целые семейства объектов
    protected abstract CakeFact makeCake(); //only available for inheritance

    public void  takeCake(){ //The method does not return anything and is available to everyone.
        CakeFact cake = makeCake();
        cake.bake();
    }
}