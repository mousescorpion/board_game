import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;

public class Board extends JPanel {
    private int width;
    private int height;
    private ImageDisplay[][] imageDisplays;
    private ArrayList<int[]> redPieces = new ArrayList<>();
    private ArrayList<int[]> bluePieces = new ArrayList<>();

    public Board(int w, int h){
        super(new GridLayout(w,h));
        imageDisplays=new ImageDisplay[w][h];
        for(int i =0;i<w*h;i++) {
            ImageDisplay a=new ImageDisplay();
            add(a);
            imageDisplays[i%w][i/w]=a;
        }
        width=w;
        height=h;
    }

    public void setCoordinate(int x, int y, String f){
        imageDisplays[x][y].changeImage(f);
    }

    public void updateSelf(String act, String f){
        //Change the board based on the state of the board
        if(act.equals("red")&&redPieces.isEmpty()){
            int[] position = new int[2];

            //Replace this
            position[1]=height-1;
            position[0]=width/2;
            redPieces.add(position);
        }
        else{
            //YOUR CODE HERE
        }
        if(act.equals("red")){
            for(int[] i:redPieces){
                setCoordinate(i[0],i[1],f);
            }
        }
    }
}
