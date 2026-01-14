package Cells;

import java.awt.Graphics2D;

public class Cell {


    private int m_x;
    private int m_y;

    public Cell(int x, int y){
        m_x=x;
        m_y=y;
    }

    public int getX(){
        return m_x;
    }

    public int getY(){
        return m_y;
    }

    public void move(int x, int y){
        m_x=x;
        m_y=y;
    }
    public void draw(Graphics2D g2d){
        g2d.fillRect(m_x*10, m_y*10, 10, 10);
    }
    public boolean collid(Cell c){
        return m_x==c.m_x&&m_y==c.m_y;
    }
    public boolean collid(int x,int y){
        return m_x==x&&m_y==y;
    }
}