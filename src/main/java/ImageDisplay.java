import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class ImageDisplay extends JPanel {

    private BufferedImage image;

    public ImageDisplay() {
        try {
            //Automatically sets the image display to the blank board square
            image = ImageIO.read(new File("C:\\Users\\mouse\\OneDrive\\Desktop\\gh repo clone athenian-apcs\\hw02-calculator-bot-mousescorpion\\Game_Game\\src\\pixil-frame-board.png"));
        } catch (IOException ex) {
            // handle exception
        }
    }

    public void changeImage(String path){
        try {
            image = ImageIO.read(new File(path));
        } catch (IOException ex) {
            System.out.println("Incorrect path or other error");
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int panelWidth = getWidth();
        int panelHeight = getHeight();
        Graphics2D g2d = (Graphics2D) g;
        g2d.drawImage(image, 0, 0, panelWidth, panelHeight, this);
    }
}
