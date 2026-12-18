package com.game.janggi;

import java.util.Iterator;
import com.game.janggi.ex.mod.Board;
import com.game.janggi.ex.mod.MoveChose;
import com.game.janggi.ex.mod.Moveable;
import com.game.janggi.ex.util.Move;
import com.game.janggi.ex.util.Point;
import com.game.janggi.Castle;

public enum Type implements Moveable {
  King(1, 0) {
  
    public Iterator<MoveChose> moveable(Point nowpoint, Piece piece, Board board) {
 
 Castle zone = Castle.zone(nowpoint);
 Move move = zone.direction(nowpoint);
switch(zone){
case Edge:
  moveChack(move.cw().go(nowpoint),piece,board);
   moveChack(move.go(nowpoint),piece,board);
 moveChack(move.ccw().go(nowpoint),piece,board);
break;
case Wall:
 moveChack(move.spin(-2).go(nowpoint),piece,board);
 moveChack(move.go(nowpoint),piece,board);
 moveChack(move.spin(2).go(nowpoint),piece,board);
break;
case Center:
for(int s=0; s< 8; s++){
  moveChack(move.spin(s).go(nowpoint),piece,board);
  }
  break;
default:
}
      return null;
    }
  }, //
  Cha(2, 14) {
    public Iterator<MoveChose> moveable(Point nowpoint, Piece piece, Board board) {
      Point tmp;
      for (int loop = 0; loop < 4; loop++) {
        tmp = nowpoint;
        Move move = Move.orthogonal(loop);
        while (move.isScope(tmp)) {
          tmp = move.go(tmp);
          if (!moveChack(tmp, piece, board))
            break;
        }
      }
      
      Castle zone = Castle.zone(nowpoint);
      if (zone != null) {
        switch (zone) {
          case Center:
          for (int loop = 0; loop < 4; loop++) {
        Move move = Move.diagonal(loop);
       moveChack(move.go(nowpoint), piece, board);
        }
            break;
          case Edge:
            Move move = zone.direction(nowpoint);
            tmp = move.go(nowpoint);
            if (moveChack(tmp, piece, board)) {
              moveChack(move.go(tmp), piece, board);
            }
            break;
          default:
        }
      }
      // return points.getMovable();
      return null;
    }
  }, //

  Po(3, 8) {

    public Iterator<MoveChose> moveable(Point nowpoint, Piece piece, Board board) {
      Point tmp;
      for (int loop = 0; loop < 4; loop++) {
        tmp = nowpoint;
        Move move = Move.orthogonal(loop);
        while (move.isScope(tmp)) {
          tmp = move.go(tmp);
          if (!board.isVacant(tmp)) {
            if (board.getPiece(tmp).isPo())
              break;
            while (move.isScope(tmp)) {
              tmp = move.go(tmp);
              if (!moveChack(tmp, piece, board))
                break;
            }
            break;
          }
        }
      }
      Castle zone = Castle.zone(nowpoint);
      if (zone == Castle.Edge) {
      Move move =zone.direction(nowpoint);
        tmp = move.go(nowpoint);
        if (!board.isVacant(tmp) && !board.getPiece(tmp).isPo())
          moveChack(move.go(tmp), piece, board);
      }

      return null;
    }
  }, //
  Ma(4, 4) {
    public Iterator<MoveChose> moveable(Point nowpoint, Piece piece, Board board) {
      for (int d = 0; d < 4; d ++) {
        Point tmp = nowpoint;
        Move move = Move.orthogonal(d);
        if (move.isScope(nowpoint)) {
          tmp = move.go(nowpoint);
          if (board.isVacant(tmp)) {
            if (move.cw().isScope(tmp)) {
              moveChack(move.cw().go(tmp), piece, board);
            }
            if (move.ccw().isScope(tmp)) {
              moveChack(move.ccw().go(tmp), piece, board);
            }
          }
        }
      }
      return null;
    }
  }, //
  Sang(5, 3) {
    public Iterator<MoveChose> moveable(Point nowpoint, Piece piece, Board board) {
      for (int d = 0; d < 8; d += 2) {
        Point tmp = nowpoint;
        Move move = Move.orthogonal(d);
        if (move.isScope(nowpoint) && board.isVacant(tmp = move.go(nowpoint))) {
            Move move2 = move.cw();
            if (move2.isScope(tmp) && board.isVacant(move2.go(tmp))) {
              Point tmp2 = move2.go(tmp);
              if (move2.isScope(tmp2)) {
                moveChack(move2.go(tmp2), piece, board);
              }
            }
            move2 = move.ccw();
            if (move2.isScope(tmp) && board.isVacant(move2.go(tmp))) {
              Point tmp2 = move2.go(tmp);
              if (move2.isScope(tmp2)) {
                moveChack(move2.go(tmp2), piece, board);
              }
            }
          }
        }
      
      return null;
    }
  }, //
  Sa(6, 3) {
    public Iterator<MoveChose> moveable(Point nowpoint, Piece piece, Board board) {
      return null;
    }
  }, //
  Jol(7, 1) {
    public Iterator<MoveChose> moveable(Point nowpoint, Piece piece, Board board) {
      if (Move.LEFT.isScope(nowpoint)) {
        moveChack(Move.LEFT.go(nowpoint), piece, board);
      }
      if (Move.RIGHT.isScope(nowpoint)) {
        moveChack(Move.RIGHT.go(nowpoint), piece, board);
      }
      Move move = (piece.group == Group.Han) ? Move.DOWN : Move.UP;
      if (move.isScope(nowpoint)) {
        moveChack(move.go(nowpoint), piece, board);
      }

     Castle castle = Castle.zone(nowpoint);
            switch (castle) {
              case Center: // Center
              switch(piece.group){
                case Cho:
                moveChack(Move.RIGHTUP.go(nowpoint), piece, board);
                moveChack(Move.LEFTUP.go(nowpoint), piece, board);
                break;
                case Han:
                 moveChack(Move.RIGHTDOWN.go(nowpoint), piece, board);
                moveChack(Move.LEFTDOWN.go(nowpoint), piece, board);
              }               
                break;
              case Edge:
               move = Castle.Edge.direction(nowpoint);
              switch(move){
              case RIGHTDOWN:
                moveChack(move.go(nowpoint), piece, board);
                break;
              case LEFTDOWN:
                moveChack(move.go(nowpoint), piece, board);
              break;
              case RIGHTUP:
                moveChack(move.go(nowpoint), piece, board);
                break;
              case LEFTUP:
                moveChack(move.go(nowpoint), piece, board);
                break;
              default:
              }
              break;
              default:
            }
      return null;
    }
  };

  public final int code;
  public final int score;

  private Type(int code, int score) {
    this.code = code;
    this.score = score;
  }

  public abstract Iterator<MoveChose> moveable(Point nowpoint, Piece piece, Board board);

  private static boolean moveChack(Point p, Piece piece, Board board) {
    Piece tmp_piece = board.getPiece(p);
    if (tmp_piece == null) { // 빈공간
      // points.add(p);
      return true;
    }
    if (piece.isEnemy(tmp_piece)) { // 잡을수있는말
      // points.add(p);
    }
    return false;
  }
}


/*
빈칸
말있음
허들 (포)
이동경로 (포,마,상)
이동가능칸

*/