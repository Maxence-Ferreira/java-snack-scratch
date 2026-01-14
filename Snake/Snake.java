package Snake;

import java.awt.Graphics2D;
import java.util.ArrayList;
import Cells.*;

public class Snake{
    private SnakeCell m_head,m_tail;
    private int length;
    private int x,y,dx,dy;

    public Snake(int startLength){
        x=10;y=10;dx=1;dy=0;
        length=startLength;
        m_tail=m_head = new SnakeCell(10,10);
        for(int i=1;i<startLength;i++)
            m_tail.setPrev(m_tail=new SnakeCell(10-i,10));
    }

    public Snake(int x,int y,int startLength){
        this.x=x;this.y=y;dx=1;dy=0;
        length=startLength;
        m_tail=m_head = new SnakeCell(x,y);
        for(int i=1;i<startLength;i++)
            m_tail.setPrev(m_tail=new SnakeCell(x-i,y));
    }

    public void move(){
        SnakeCell n_head=m_tail;
        m_tail=m_tail.getNext();
        n_head.setNext(null);
        n_head.setPrev(m_head);
        n_head.move(x=x+dx, y=y+dy);
        m_head=n_head;
    }
    public void grow(){
        SnakeCell n_head=new SnakeCell(x=x+dx, y=y+dy,m_head);
        m_head=n_head;
        length++;
    }

    public boolean selfCollid(){
        SnakeCell curr=m_tail;
        while(curr!=m_head)
        {
            if(curr.collid(m_head))return true;
            curr=curr.getNext();
        }
        return false;
    }

    public boolean collid(Cell c){
        SnakeCell curr=m_tail;
        while(curr!=null)
        {
            if(curr.collid(c))return true;
            curr=curr.getNext();
        }
        return false;
    }

    public boolean headCollid(Cell c){
        return m_head.collid(c);
    }

    public Cell headCollid(ArrayList<Cell> c){
        for(Cell cell : c)
            if(m_head.collid(cell))
                return cell;
        return null;
    }

    public void draw(Graphics2D g2d)
    {
        SnakeCell curr=m_tail;
        while(curr!=null)
        {
            curr.draw(g2d);
            curr=curr.getNext();
        }
    }

    public void turn(int dx, int dy)
    {
        if(!m_head.getPrev().collid(x+dx,y+dy))
        {
            this.dx=dx;
            this.dy=dy;
        }
    }
    public int getX()
    {
        return x;
    }
    public int getY()
    {
        return y;
    }
    public int getLength()
    {
        return length;
    }
}