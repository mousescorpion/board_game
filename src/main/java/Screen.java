import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class Screen implements ActionListener {
    private Board board;
    public Screen() {

        JFrame frame = new JFrame("Game");
        frame.setLayout(new BorderLayout());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //Size of board
        board = new Board(6,6);

        JPanel buttons = new JPanel(new FlowLayout());
        JButton moveButton = new JButton("Move");
        buttons.add(moveButton);
        JButton addButton = new JButton("Add");
        buttons.add(addButton);

        frame.add(buttons, BorderLayout.SOUTH);

        moveButton.addActionListener(this);
        addButton.addActionListener(this);

        JLabel info = new JLabel("Information:");
        frame.add(info,BorderLayout.WEST);

        //ADD CODE HERE
        //The board should not be stretched with the size of the frame
        frame.add(board);

        frame.setSize(450, 450);
        frame.setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if(e.getActionCommand().equals("Move")) {
            //How to move pieces? CODE
            board.repaint();
        }
        else if(e.getActionCommand().equals("Add")){
            //Adds a red piece
            board.updateSelf("red","C:\\Users\\mouse\\OneDrive\\Desktop\\gh repo clone athenian-apcs\\hw02-calculator-bot-mousescorpion\\Game_Game\\src\\pixil-frame-red.png");
        }

        //Calls function for the opponent to move
        opponentAction();
    }

    public void opponentAction(){
        //Sample AI
        board.updateSelf("blue","C:\\Users\\mouse\\OneDrive\\Desktop\\gh repo clone athenian-apcs\\hw02-calculator-bot-mousescorpion\\board_game\\src\\main\\java\\pixil-frame-blue.png");
        board.repaint();
    }
}
