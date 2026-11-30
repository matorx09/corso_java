package corr_stud;

import java.util.Scanner;

public class Personaggio {

Scanner tastiera = new Scanner(System.in);
private int vitaMax ;
private int vita;
private int livello;
private int esperienza;

public Personaggio(){
setVita(100);
setVitaMax(100);
setLivello(1);
setEsperienza(0);
}

//metodi getter e setter
public int getVita(){
return vita;
}

public int setVita(int vita){
this.vita = vita;
return vita;
}
public int getVitaMax(){
return vitaMax;
}
public void setVitaMax (int vitaMax){
this.vitaMax = vitaMax;
}

public int getLivello (){
return livello;
}
public void setLivello(int livello){
this.livello = livello;
}

public int getEsperienza(){
return esperienza;
}

public void setEsperienza(int esperienza){
this.esperienza = esperienza;
}

public void Personaggio(){
setVita(100);
setVitaMax(100);
setLivello(1);
setEsperienza(0);
}
public void personaggio(int vitaMax){

setVita(vitaMax);

}

}