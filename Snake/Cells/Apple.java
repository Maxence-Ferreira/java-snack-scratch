package Cells;

import java.awt.Graphics2D;
import java.awt.Color;

public class Apple extends Cell 
{
    public Apple(int x,int y)
    {
        super(x,y);
    }
    //
    @Override
    public void draw(Graphics2D g2d)
    {
        g2d.setColor(Color.ORANGE);
        super.draw(g2d);
    }
}