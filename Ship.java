package org.example;

import java.util.HashSet;
import java.util.Set;

public class Ship {
    public String id;
    public int size;
    public int xCoordinate;
    public int yCoordinate;
    public String playerId;
    public Set<Coordinates> coordinateOccupied = new HashSet<>();
    public Set<Coordinates> destroyed = new HashSet<>();


    public Ship( String id, int size,int xCoordinate,int yCoordinate,String playerId){
        this.id=id;
        this.size=size;
        this.xCoordinate=xCoordinate;
        this.yCoordinate=yCoordinate;
        this.playerId=playerId;


        for(int i=xCoordinate;i<(xCoordinate+size);i++){
            for(int j=yCoordinate;j<(yCoordinate-size);j++){
                this.coordinateOccupied.add(new Coordinates(i,j));
            }
        }
    }

    public boolean isDestroyed(){
        return  this.coordinateOccupied.size()==this.destroyed.size();
    }
}
