package org.example;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Player {
    public String id;
    public int startX;
    public int endX;
    public int N;
    public Map<String,Ship> ships = new HashMap<>();
    public Set<Coordinates> firedCoordinates = new HashSet<>();


    public Player(String id,int startX,int endX,int N){
        this.id=id;
        this.startX=startX;
        this.endX=endX;
        this.N=N;
    }
}
