package Snake;
import javax.swing.*;
import java.awt.*;

public class Pane extends JPanel {
    private Game m_game;

    public Pane(Game game) {
        super();
        m_game = game;
        super.setBackground(Color.white);
        setPreferredSize(new Dimension(400, 400));
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        m_game.draw(g);
    }
}