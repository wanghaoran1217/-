package One;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.*;
import java.net.*;

public class show {
	JFrame jFrame=new JFrame("五子棋(白)");
    JDialog jDialog=new JDialog(jFrame,true);
    JButton jButton=new JButton("确认");

    chessBoard board=new chessBoard();

    OutputStream os;
    DataOutputStream dos;

    public void init() throws IOException {
        jFrame.setBounds(800,160,518,538);
        jFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        jFrame.add(board);
        jFrame.setVisible(true);

        Socket socket=new Socket("127.0.0.1",6666);
        InputStream is=socket.getInputStream();
        DataInputStream dis=new DataInputStream(is);
        os=socket.getOutputStream();
        dos=new DataOutputStream(os);

        board.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int x=(e.getX()+ board.get_size()/2-20)/ board.get_size();
                int y=(e.getY()+ board.get_size()/2-20)/ board.get_size();
                if(board.isLegal(x,y)){
                    try {
                        dos.writeUTF(x+","+y);
                        dos.flush();
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }
                    board.addChess(new chessLocation(-1,x,y));
                    board.addLocation(x,y,-1);
                    if(board.isWin(x,y,-1)){
                        jButton.addActionListener(new ActionListener() {
                            @Override
                            public void actionPerformed(ActionEvent e) {
                                jDialog.dispose();
                            }
                        });
                        jDialog.setTitle("白棋获胜了");
                        jDialog.add(jButton);
                        jDialog.setLocation(950,450);
                        jDialog.pack();
                        jDialog.setVisible(true);
                        System.exit(0);
                    }

                }

            }
        });

        while(true){
            try{
                String read1=dis.readUTF();
                String[] part= read1.split(",");
                int x1=Integer.valueOf(part[0]);
                int y1=Integer.valueOf(part[1]);

                board.addChess(new chessLocation(1,x1,y1));
                board.addLocation(x1,y1,1);
                if(board.isWin(x1,y1,1)){
                    jButton.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            jDialog.dispose();
                        }
                    });
                    jDialog.setTitle("黑棋获胜了");
                    jDialog.add(jButton);
                    jDialog.setLocation(950,450);
                    jDialog.pack();
                    jDialog.setVisible(true);
                    System.exit(0);
                }
            } catch (Exception e) {
                break;
            }

        }
        socket.close();
        dis.close();
        dos.close();
    }

    public static void main(String[] args) throws Exception {
        new show().init();
    }
	
}
