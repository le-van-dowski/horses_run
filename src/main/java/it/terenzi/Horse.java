package it.terenzi;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Horse extends Thread {
    
    private int progress = 0;
    private static final int MAX = 100;
    private String idH;
    private static int i = 0;
    private final Random r = new Random();
    private static List<Horse> ranking = new ArrayList<>();
    private float time=0;

    public Horse( List<Horse> ranked){
        ranking=ranked;
        this.idH = "h" + i;
        i++;
    }

    @Override
    public void run(){

        int random=r.nextInt(300) + 100;
        while(progress<MAX){

            try{
                Thread.sleep(random);//si ferma per random tempo
                
            }catch (InterruptedException e){
                e.printStackTrace();
            }

            progress += r.nextInt(5);
            time +=random;
        }

        synchronized(ranking){
            ranking.add(this);
            ranking.sort((h1, h2) -> Float.compare(h1.time, h2.time));//ordina in base alla comparazione h1,h2
        }
    }

    public int getProgress(){
        return progress;
    }

    public String getIdH(){
        return idH;
    }

    public float getTime(){
        return time;
    }
}
