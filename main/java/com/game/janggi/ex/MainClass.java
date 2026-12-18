package com.game.janggi.ex;

import com.game.janggi.ex.util.Move;
import com.game.janggi.ex.util.PieceBuild;
import com.game.janggi.ex.util.Point;
import com.game.janggi.Castle;

public class MainClass {

  public static void msg(String msg) {
    System.out.println(msg);
  }

  public static void main(String[] args) {
    msg("Janggi king");
    Point point = Point.in(4, 8);

    msg(point.toString());
msg("==========");
    PieceBuild pb = new PieceBuild();
    pb.set("1732127");
    msg("1732127");

    for (Move m : Move.values()) {
      msg(m.name());
    }
   //* 
    for(int s=-8; s< 8; s++){
    msg("S("+s+") s&3("+(s&3)+")<<1 = "+((s & 3) << 1));
    }
   // */
    msg("≈=≠========");
    
Point nowpoint = Point.in(3,0);
 Castle zone = Castle.zone(nowpoint);
 Move move = zone.direction(nowpoint);
 msg("point "+nowpoint+" direction "+move+" Castle "+zone);
switch(zone){
case Edge: 

msg("direction "+move.cw()+ " point"+ move.cw().go(nowpoint));
  msg("direction "+move+ " point"+ move.go(nowpoint));
  msg("direction "+move.ccw()+ " point"+ move.ccw().go(nowpoint));
break;
case Wall:

  msg("direction "+move.spin(-2)+ " point"+ move.spin(-2).go(nowpoint));
  msg("direction "+move+ " point"+ move.go(nowpoint));
  msg("direction "+move.spin(2)+ " point"+ move.spin(2).go(nowpoint));

break;
case Center:

for(int s=0; s< 8; s++){
  msg(move.spin(s).toString());
  
}
default:
}
  }
}
