class Chocolate implements Cake{ // for work with interface
    @Override //inheritance, parent for intf
    public void bake(){ //метод ничего не возвращает и доступен всем.
        System.out.println("It is a choco Cake!!!");
    }
}