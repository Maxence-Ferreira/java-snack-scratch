package Snake;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;
import Cells.*;

public class Game extends JFrame implements Runnable, KeyListener {
    JButton restartButton;
    JLabel restartLabel;
    
    private Pane m_graphics;
    private Thread m_game_loop;
    private boolean m_running;
    private int m_speed;

    private Snake snake;
    private ArrayList<Cell> apples;

    public Game() {
        super("Snake Game");
        m_running = false;
        m_speed=10;

        addKeyListener(this);        
        setResizable(false);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        m_graphics = new Pane(this);
        setContentPane(m_graphics);
        pack();
        setVisible(true);
        
        restartLabel = new JLabel("score: 0");
        add(restartLabel);
        restartLabel.setFocusable(false);
        restartLabel.setVisible(true);
        
        restartButton = new JButton("Restart");
        add(restartButton);
        restartButton.setFocusable(false);
        restartButton.addActionListener(e -> {
            restartButton.setVisible(false);
            restartLabel.setVisible(false);
            m_game_loop = new Thread(this);
            m_game_loop.start();
        });
        restartButton.setVisible(false);
        
        m_game_loop = new Thread(this);
        m_game_loop.start();
    }
    public void start() {
        snake=new Snake(10,10,5);
        apples=new ArrayList<>();
        Random r = new Random();
        Apple tmp;
        for(int i = 0;i<3;i++)
        {
            apples.add(tmp=new Apple(r.nextInt()%20+20,r.nextInt()%20+20));
            while(snake.collid(tmp))
                tmp.move(r.nextInt()%20+20,r.nextInt()%20+20);
        }
        m_running = true;
    }
    private boolean loop() {
        // Logic
        // Check eat
        Cell eaten=snake.headCollid(apples);
        if(eaten==null)
            snake.move();
        else
        {
            apples.remove(eaten);
            Random r = new Random();
            Apple tmp=new Apple(r.nextInt()%20+20,r.nextInt()%20+20);
            apples.add(tmp);
            while(snake.collid(tmp))
                tmp.move(r.nextInt()%20+20,r.nextInt()%20+20);
            snake.grow();
            restartLabel.setText("score: "+(snake.getLength()-5));
        }
        // Check lose
        if(
            snake.selfCollid()||
            snake.getX()<0||snake.getX()>=40||
            snake.getY()<0||snake.getY()>=40)
        {
            restartButton.setVisible(true);
            restartLabel.setText("Game Over! Your score: "+(snake.getLength()-5));
            m_running=false;
            repaint();
            return false;
        }
        return true;
    }
    public void draw(Graphics g) {
        if(!m_running) return;
        Graphics2D g2d = (Graphics2D) g;
        g2d.setColor(Color.GRAY);
        g2d.fillRect(0, 0, 400, 400);
        for(Cell a : apples) a.draw(g2d);
        snake.draw(g2d);
    }

    public static void main(String[] args) {
        Game g = new Game();
    }
    @Override
    public void run() {
        start();
        while (loop()&&m_game_loop!=null) {
            // Repaint graphics
            repaint();
            try {
                Thread.sleep(1000/m_speed);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
    @Override
    public void keyPressed(KeyEvent e) {
        if(e.getKeyCode()==KeyEvent.VK_UP)
            snake.turn(0,-1);
        else if(e.getKeyCode()==KeyEvent.VK_DOWN)
            snake.turn(0,1);
        else if(e.getKeyCode()==KeyEvent.VK_LEFT)
            snake.turn(-1,0);
        else if(e.getKeyCode()==KeyEvent.VK_RIGHT)
            snake.turn(1,0);
    }
    @Override
    public void keyReleased(KeyEvent e) {
        // Handle key releases
    }
    @Override
    public void keyTyped(KeyEvent e) {
        // Handle key types
    }
}