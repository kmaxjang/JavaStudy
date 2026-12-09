package com.game.janggi;

import java.util.Iterator;
import com.game.janggi.ex.mod.Board;
import com.game.janggi.ex.mod.MoveChose;
import com.game.janggi.ex.mod.Moveable;
import com.game.janggi.ex.util.Move;
import com.game.janggi.ex.util.Point;
import com.game.janggi.Piece;

public enum Type implements Moveable {
  King(1, 0) {
    public Iterator<MoveChose> moveable(Point nowpoint, Piece piece, Board board) {
  
  Move move = Board.castle.get(nowpoint);
  
  if(move != null){
    switch(move){
      case UP:
      for(int s=0; s< Move.direction.length; s++)
  {
    moveChack(Move.direction[s].go(nowpoint), piece, board);
  }    break;
      default:
      for(int s=-1; s< 2; s++){
        moveChack(move.spin(s).go(nowpoint),piece.board);
      }
    }
  }else{
  
    for(int s= 0; s < 3;s +=2){
      moveChack(move.spin(s).go(nowpoint),piece,board);
    }
  }

      return null;
    }    
  }, //
  Cha(2, 14) {
    public Iterator<MoveChose> moveable(Point nowpoint, Piece piece, Board board) {
      Point tmp;
      for (int loop = 0; loop < Move.direction.length; loop += 2) {
        tmp = nowpoint;
        Move move = Move.direction(loop);
        while (move.isScope(tmp)) {
          tmp = move.go(tmp);
          if (!moveChack(tmp, piece, board)) break;  
        }
      }
      Move move = Board.castle.get(nowpoint);
      if (move != null) {
        switch (move) {
          case UP:
            moveChack(Move.RIGHTUP.go(nowpoint), piece, board);
            moveChack(Move.RIGHTDOWN.go(nowpoint), piece, board);
            moveChack(Move.LEFTDOWN.go(nowpoint), piece, board);
            moveChack(Move.LEFTUP.go(nowpoint), piece, board);
            break;
          default:
          tmp = move.go(nowpoint);
            if (moveChack(tmp, piece, board)) {
              moveChack(move.go(tmp), piece, board);
            }
        }
      }
      // return points.getMovable();
      return null;
    }
  }, //

  Po(3, 8) {

    public Iterator<MoveChose> moveable(Point nowpoint,Piece piece, Board board) {
      Point tmp;
      for (int loop = 0; loop < Move.direction.length; loop += 2) {
        tmp = nowpoint;
        Move move = Move.direction(loop);
        while (move.isScope(tmp)) {
          tmp = move.go(tmp);
          Piece hadle = board.getPiece(tmp);
          if (hadle != null) {
            if (hadle.isPo())
              break;
            while (move.isScope(tmp)) {
              tmp = move.go(tmp);
              if (!moveChack(tmp,piece,board))
                break;             
            }
            break;
          }
        }
      }
      Move move = Board.castle.get(nowpoint);
      if (move != null && move != Move.UP) {
         tmp = move.go(nowpoint);
         Piece hadle = board.getPiece(tmp);
         if (hadle != null && !hadle.isPo())
            moveChack(move.go(tmp), piece, board);
      }
    
      return null;
    }
  }, //
  Ma(4, 4) {
    public Iterator<MoveChose> moveable(Point nowpoint,Piece piece, Board board) {
      for (int d = 0; d < 8; d += 2) {
        Point tmp = nowpoint;
        Move move = Move.UP.spin(d)
        if (move.isScope(tmp)) {
          tmp = move.go(tmp);
          if (board.getPiece(tmp) == null) {  
            if (move.spin(1).isScope(tmp)) {
              moveChack(move.spin(1).go(tmp), piece, board);
            }
            if (move.spin(-1).isScope(tmp)) {
              moveChack(move.spin(-1).go(tmp), piece, board);
            }
          }
        }
      }
      return null;
    }
  }, //
  Sang(5, 3) {
    public Iterator<MoveChose> moveable(Point nowpoint, Board board) {
      for (int d = 0; d < 8; d += 2) {
        Point tmp = nowpoint;
        Move move = Move.UP.spin(d);
        if (move.isScope(tmp)) {
          tmp = move.go(tmp);
          if (board.getPiece(tmp) == null) {
          Move move2 = move.spin(1);
            if (move2.isScope(tmp)) {
              Point tmp2 = move2.go(tmp);
              if (board.getPiece(tmp2) == null && move2.isScope(tmp2)) {
              moveChack(move2.go(tmp2), piece, board);
              }
            }
            move2 = move.spin(-1);
            if (move2.isScope(tmp)) {
              Point tmp2 = move2.go(tmp);
              if (board.getPiece(tmp2) == null && move2.isScope(tmp2)) {
              moveChack(move2.go(tmp2), piece, board);
              }
            }
          }
        }
      }    
      return null;
    }
  }, //
  Sa(6, 3) {
    public Iterator<MoveChose> moveable(Point nowpoint, Board board) {
      return null;
    }
  }, //
  Jol(7, 1) {
    public Iterator<MoveChose> moveable(Point nowpoint, Board board) {
      if (Move.LEFT.isScope(nowpoint)) {
        moveChack(Move.LEFT.go(nowpoint), piece, board);
      }
      if (Move.RIGHT.isScope(nowpoint)) {
        moveChack(Move.RIGHT.go(nowpoint), piece, board);
      }
      Move move = (piece.group() == Group.Han) ? Move.DOWN : Move.UP;
      if (move.isScope(nowpoint)) {
        moveChack(move.go(nowpoint), piece, board);
      }

      move = Board.castle.get(nowpoint);    
      if (move != null) {
        switch (piece.group()) {
          case Han:
            switch (move) {
              case UP: // Center
                moveChack(Move.RIGHTDOWN.go(nowpoint), piece, board);
                moveChack(Move.LEFTDOWN.go(nowpoint), piece, board);
                break;
              case RIGHTDOWN:
                moveChack(move.go(nowpoint), piece, board);
                break;
              case LEFTDOWN:
                moveChack(move.go(nowpoint), piece, board);
              default:
            }
            break;
          case Cho:
            switch (move) {
              case UP: // Center
                moveChack(Move.RIGHTUP.go(nowpoint), piece, board);
                moveChack(Move.LEFTUP.go(nowpoint), piece, board);
                break;
              case RIGHTUP:
                moveChack(move.go(nowpoint), piece, board);
                break;
              case LEFTUP:
                moveChack(move.go(nowpoint), piece, board);
              default:
            }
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

  public abstract Iterator<MoveChose> moveable(Point nowpoint,Piece piece, Board board);

  private boolean moveChack(Point p, Piece piece, Board board) {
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
