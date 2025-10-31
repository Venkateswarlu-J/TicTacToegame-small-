import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
public class TicTacToe {
    int boardHeight=650;
    int boardWidth=600;

    JFrame frame=new JFrame("TicTacToe");
    JLabel label=new JLabel();
    JPanel lJPanel=new JPanel();
    JPanel boardJPanel=new JPanel();

    JButton[][] board=new JButton[3][3];
    String playerX="X";
    String playerY="O";
    String currentPlayer=playerX;
    boolean gameOver=false;
    int turns=0;
    TicTacToe(){
        frame.setVisible(true);
        frame.setSize(boardHeight, boardHeight);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.setLayout(new BorderLayout());

        label.setBackground(Color.white);
        label.setForeground(Color.darkGray);
        label.setFont(new Font("Arial", Font.BOLD, 50));
        label.setHorizontalAlignment(JLabel.CENTER);
        label.setText("Tic Tac Toe");

        lJPanel.setLayout(new BorderLayout());
        lJPanel.add(label);
        frame.add(lJPanel,BorderLayout.NORTH);

        boardJPanel.setLayout(new GridLayout(3,3));
        frame.add(boardJPanel);
        for(int r=0;r<3;r++){
            for(int c=0;c<3;c++){
                JButton tile=new JButton();
                board[r][c]=tile;
                boardJPanel.add(tile);

                tile.setBackground(Color.darkGray);
                tile.setForeground(Color.white);
                tile.setFont(new Font("Arial", Font.BOLD, 120));
                tile.setFocusable(false);

                tile.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e){
                        if(gameOver){
                            label.setText(currentPlayer+" is winner");
                            return;
                        }
                        JButton tile=(JButton)e.getSource();
                        if(tile.getText()==""){
                            tile.setText(currentPlayer);
                            turns++;
                            checkWinner();
                            if(!gameOver){
                                currentPlayer=(currentPlayer==playerX)?playerY:playerX;
                                label.setText(currentPlayer+" 's Turn");
                            }
                            
                        }
                        
                        
                    }
                });
            }
        }
    }
    public void checkWinner(){
        for(int r=0;r<3;r++){
            if(board[r][0].getText()=="") continue;
            if(board[r][0].getText()==board[r][1].getText()
            &&board[r][1].getText()==board[r][2].getText()){
                for(int i=0;i<3;i++){
                    setWinner(board[r][i]);
                }
                gameOver=true;
                return;
            }
        }
        for(int c=0;c<3;c++){
            if(board[0][c].getText()=="") continue;
            if(board[0][c].getText()==board[1][c].getText()&&board[1][c].getText()==board[2][c].getText()){
                for(int i=0;i<3;i++){
                    setWinner(board[i][c]);
                }
                gameOver=true;
                return;
            }
        }
            if(board[0][0].getText()==board[1][1].getText()&&board[1][1].getText()==board[2][2].getText()&&board[0][0].getText()!=""){
                for(int i=0;i<3;i++){
                    setWinner(board[i][i]);
                }
                gameOver=true;
                return;
            }
            if(board[0][2].getText()==board[1][1].getText()&&board[1][1].getText()==board[2][0].getText()&&board[0][2].getText()!=""){
                setWinner(board[0][2]);
                setWinner(board[1][1]);
                setWinner(board[2][0]);
                gameOver=true;
                return;
            }
            if(turns==9){
                for(int r=0;r<3;r++){
                    for(int c=0;c<3;c++){
                        setColor(board[r][c]);
                    }
                }
                label.setText("Tie");
                gameOver=true;
                //TicTacToe s=new TicTacToe();
                return;
            }
    }
    public void setColor(JButton tile){
        tile.setBackground(Color.orange);
        tile.setForeground(Color.red);
    }
    public void setWinner(JButton tile){
        tile.setForeground(Color.gray);
        tile.setBackground(Color.green);
        label.setText(currentPlayer+" is winner");
    }
}
