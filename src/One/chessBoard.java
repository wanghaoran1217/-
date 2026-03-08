package One;

import java.awt.*;
import java.util.ArrayList;

public class chessBoard extends Canvas{
    private static final int BOARD_SIZE=15;
    private static final int MARGIN=20;
    ArrayList<chessLocation> locations=new ArrayList<>();
    private int chessColor[][]=new int[BOARD_SIZE][BOARD_SIZE];
    private int score[][]=new int[BOARD_SIZE][BOARD_SIZE];

    @Override
    public void paint(Graphics g) {
        //super.paint(g);
        int size=(getWidth()-MARGIN*2)/(BOARD_SIZE-1);
        for(int i=0;i<BOARD_SIZE;i++){
            g.drawLine(MARGIN,MARGIN+size*i,MARGIN+size*14,MARGIN+size*i);
            g.drawLine(MARGIN+size*i,MARGIN,MARGIN+size*i,MARGIN+size*14);
        }
        for(int i=0;i<locations.size();i++){
            chessLocation location=locations.get(i);
            if(location.getOwner()==1){
                g.setColor(Color.BLACK);
            } else if (location.getOwner()==-1) {
                g.setColor(Color.LIGHT_GRAY);
            }
            g.fillOval(MARGIN+location.getX()*size-size/2,MARGIN+location.getY()*size-size/2,size,size);
        }
    }

    public void addChess(chessLocation location){
        locations.add(location);
        repaint();
    }
    public int get_size(){
        return (getWidth()-MARGIN*2)/(BOARD_SIZE-1);
    }
    public boolean isLegal(int x,int y){
        if(x>=0&&x<BOARD_SIZE&&y>=0&&y<BOARD_SIZE&&chessColor[x][y]==0){
            return true;
        }
        return false;
    }
    public void addLocation(int x,int y,int owner){
        chessColor[x][y]=owner;
    }

    public boolean isWin(int x,int y,int owner){
        int sum=0;
        for(int i=x-1;i>=0;i--){
            if(chessColor[i][y]==owner){
                sum++;
            }
            else{
                break;
            }
        }
        for(int i=x+1;i<BOARD_SIZE;i++){
            if(chessColor[i][y]==owner){
                sum++;
            }
            else{
                break;
            }
        }
        if(sum>=4){
            return true;
        }
        sum=0;
        for(int i=y-1;i>=0;i--){
            if(chessColor[x][i]==owner){
                sum++;
            }
            else{
                break;
            }
        }
        for(int i=y+1;i<BOARD_SIZE;i++){
            if(chessColor[x][i]==owner){
                sum++;
            }
            else{
                break;
            }
        }
        if(sum>=4){
            return true;
        }
        sum=0;
        for(int i=x-1,j=y-1;i>=0&&j>=0;i--,j--){
            if(chessColor[i][j]==owner){
                sum++;
            }
            else{
                break;
            }
        }
        for(int i=x+1,j=y+1;i<BOARD_SIZE&&j<BOARD_SIZE;i++,j++){
            if(chessColor[i][j]==owner){
                sum++;
            }
            else{
                break;
            }
        }
        if(sum>=4){
            return true;
        }
        sum=0;
        for(int i=x+1,j=y-1;i<BOARD_SIZE&&j>=0;i++,j--){
            if(chessColor[i][j]==owner){
                sum++;
            }
            else{
                break;
            }
        }
        for(int i=x-1,j=y+1;i>=0&&j<BOARD_SIZE;i--,j++){
            if(chessColor[i][j]==owner){
                sum++;
            }
            else{
                break;
            }
        }
        if(sum>=4){
            return true;
        }

        return false;
    }
}
