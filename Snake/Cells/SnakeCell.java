package Cells;

import java.awt.Graphics2D;
import java.awt.Color;

public class SnakeCell extends Cell{
    private SnakeCell prev,next;
    public SnakeCell(int x, int y){
        super(x,y);
        next=prev=null;
    }
    public SnakeCell(int x, int y, SnakeCell prev){
        super(x,y);
        this.prev=prev;
        next=null;
        if(prev!=null)
            prev.next=this;
    }

    public SnakeCell getPrev(){
        return prev;
    }
    public SnakeCell getNext(){
        return next;
    }
    public void setPrev(SnakeCell prev){
        if(this.prev!=null)
            this.prev.next=null;
        this.prev=prev;
        if(this.prev!=null)
            this.prev.next=this;
    }
    public void setNext(SnakeCell next){
        if(this.next!=null)
            this.next.prev=null;
        this.next=next;
        if(this.next!=null)
            this.next.prev=this;
    }
    @Override
    public void draw(Graphics2D g2d){
        g2d.setColor(next==null?Color.RED:Color.GREEN);
        super.draw(g2d);
    }
}