public class TV{public class TV{
    String marca;
    int canal;
    int volume;

    TV(String marca){
        this.marca =marca;
        this.canal = 1;
        this.volume = 10;
    }

    void aumentarVolume(){
        if(volume <100) volume--;
    }

    void diminuirVolume(){
        if(volume <0) volume--;
}

void mudarCanal(int novo Canal)
{
    canal = novoCanal;

}

void mostrarStatus(){
    System.out.println("TV" + marca);
     System.out.println("Canal: " + canal);
      System.out.println("Volume:" + vcolume);

       System.out.println("---------------");
}

public static void main(String args){
    TV minhaTV = new
    TV("Samsung");
    minhaTV.mostrarStatus();
    minhaTV.mudarCanal(5);
    minhaTV.aumentarVolume();
    minhaTV.diminuirVolume();
    minhaTV.mostrarStatus();
}
}