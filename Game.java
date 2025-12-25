package org.example;

import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

public class Game {
    public int N;
    public Player playerA;
    public Player playerB;
    public String[][] gameBoard;
    public Random random = new Random();
    public Player currentPlayer;

    public void init(int N) {
        this.N = N;
        this.gameBoard = new String[N][N];
        this.playerA = new Player("A", 0, N / 2, N);
        this.playerB = new Player("B", N / 2, N, N);
        this.currentPlayer=this.playerA;
        System.out.println(N);
        for(int i=0;i<N;i++){
            for(int j=0;j<N;j++){
                this.gameBoard[i][j]=" . ";
            }
        }
    }

    public void addShip( String id, int size, int playerAx, int playerAy, int playerBx, int playerBy){
        Ship shipA = new Ship(id,size,playerAx,playerAy,"A");
        Ship shipB = new Ship(id,size,playerBx,playerBy,"B");
        updateBoard(shipA);
        updateBoard(shipB);
        playerA.ships.putIfAbsent("A-"+id,shipA);
        playerB.ships.putIfAbsent("B-"+id,shipB);
    }

    private void updateBoard(Ship ship){
        viewBattleField();
        for(Coordinates coordinates: ship.coordinateOccupied){
            System.out.println(coordinates.x+" "+coordinates.y);
            this.gameBoard[coordinates.x-1][coordinates.y-1]=ship.playerId+"-"+ship.id;
        }
//        ship.coordinateOccupied.forEach(coordinates -> {
//            this.gameBoard[coordinates.x][coordinates.y]=ship.playerId+"-"+ship.id;
//        });
    }

    public void viewBattleField(){
        for(int i=0;i<N;i++){
            for(int j=0;j<N;j++){
                System.out.print(this.gameBoard[i][j]);
            }
            System.out.println();
        }
    }

    public void startGame(){
        Coordinates coordinates = getFiringCordinates(currentPlayer);

        boolean isSuccess = checkHit(currentPlayer,coordinates);
        if(!isSuccess){
            System.out.println(currentPlayer.id+"s turn: Missile fired at ("+coordinates.x+","+coordinates.y+") “Miss”");
        }
        int[] remaining = checkRemaing(currentPlayer);
        Player opponant  = (currentPlayer.id=="A")?playerB:playerA;
        if(remaining[0]==0){
            System.out.println("GameOver. "+opponant.id+" wins.");
        }
        else if(remaining[1]==0){
            System.out.println("GameOver. "+currentPlayer.id+" wins.");
        }else{
            System.out.println("Remaining -"+ currentPlayer.id+":"+remaining[0]+","+ opponant.id+":"+remaining[1]);
        }

        currentPlayer=opponant;


    }

    public Coordinates getFiringCordinates(Player player){
        int x = random.nextInt(N-N/2+1)+N/2;
        int y = random.nextInt(N);
        Coordinates coordinates = new Coordinates(x,y);
        if(player.firedCoordinates.contains(coordinates)){
            getFiringCordinates(player);
        }else{
            player.firedCoordinates.add(coordinates);
        }
        return coordinates;
    }


    public Boolean checkHit(Player player,Coordinates coordinates){
        Player opponant  = (player.id=="A")?playerB:playerA;
        AtomicBoolean hit = new AtomicBoolean(false);
        opponant.ships.forEach((s, ship) -> {
            if(ship.coordinateOccupied.contains(coordinates)){
                hit.set(true);
                ship.destroyed.add(coordinates);
                System.out.println(currentPlayer.id+"s turn: Missile fired at ("+coordinates.x+","+coordinates.y+") “Hit” "+ship.id+" destroyed");
            }
        });
        return hit.get();
    }

    public int [] checkRemaing(Player player){
        Player opponant  = (player.id=="A")?playerB:playerA;
        int [] result = new int[2];
        AtomicInteger countA= new AtomicInteger();
        AtomicInteger countB=new AtomicInteger();
        player.ships.forEach((s, ship) -> {
            if(!ship.isDestroyed()){
                countA.getAndIncrement();
            }
        });
        opponant.ships.forEach((s, ship) -> {
            if(!ship.isDestroyed()){
                countB.getAndIncrement();
            }
        });
        result[0]=countA.get();
        result[1]=countB.get();
        return result;
    }

}




