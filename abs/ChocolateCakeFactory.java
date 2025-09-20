package abs;

 class ChocolateCakeFactory implements CakeFactory {
     @Override
     public Cake makeCake(){
         return  new ChocolateCake();
     }
}
