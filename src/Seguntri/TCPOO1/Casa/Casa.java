package Seguntri.TCPOO1.Casa;

import java.io.Serializable;

public class Casa implements Serializable{

    int habitaciones;
    int banos;
    boolean tieneTrastero;

    public Casa(int habitaciones, int banos, boolean respTrastero) {
        this.habitaciones = habitaciones;
        this.banos = banos;
        this.tieneTrastero = respTrastero;
    }

    public Casa(){
        super();
    }

    public int getHabitaciones() {
        return habitaciones;
    }

    public void setHabitaciones(int habitaciones) {
        this.habitaciones = habitaciones;
    }

    public int getBanos() {
        return banos;
    }

    public void setBanos(int banos) {
        this.banos = banos;
    }

    public boolean isTieneTrastero() {
        return tieneTrastero;
    }

    public void setTieneTrastero(boolean tieneTrastero) {
        this.tieneTrastero = tieneTrastero;
    }    
    
}