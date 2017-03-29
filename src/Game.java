import java.awt.Canvas;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.image.BufferStrategy;

import javax.swing.JFrame;

public class Game extends Canvas implements Runnable {
    public static int width = 300;
    public static int height = width /16*9;
    public static int scale = 3;
    
    private Thread thread;
    private boolean running = false;
    
    private JFrame frame;
    
    public Game() {
       
        Dimension size = new Dimension(width*scale, height*scale);
        setPreferredSize(size);
         
        frame = new JFrame();
    }
    
    public synchronized void start() {
      running = true;
      thread = new Thread(this,"Display");
      thread.run();
        }
    
    public synchronized void stop(){
      try {
          running=false;
          thread.join();
      } catch (InterruptedException e) {
          e.printStackTrace();
      }
      }
    
    public void run() {
      while(running){
        
        update();
        render();
      }
    }
    
    public void update(){
      
    }
    
    public void render(){
       
      BufferStrategy bs = getBufferStrategy();
      if(bs==null){
        createBufferStrategy(3);
        return;
      }
      
      //creo link tra graphics e buffer
      Graphics g = bs.getDrawGraphics();
      
      //g.drawImage(image, 0, 0, getWidth(), getHeight(), null);
      
      //rilascio le grafiche vecchie
      g.dispose();
      
      bs.show();
      
      
    }
    
    public static void main(String[] args){
      Game game = new Game();
      //non ridimensionabile dall'utente
      game.frame.setResizable(false);
      game.frame.setTitle("Jgame");
      //schermata impostata a valori preferiti
      game.frame.add(game);
      game.frame.pack();
      game.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
      //centro la schermata
      game.frame.setLocationRelativeTo(null);
      game.frame.setVisible(true);
      
      game.start();
    }
    
}
