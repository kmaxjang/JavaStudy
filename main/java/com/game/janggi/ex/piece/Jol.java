package com.game.janggi.ex.piece;

import java.util.Iterator;
import com.game.janggi.Group;
import com.game.janggi.ex.mod.Board;
import com.game.janggi.ex.mod.MoveChose;
import com.game.janggi.ex.mod.Piece;
import com.game.janggi.ex.mod.Moveable;
import com.game.janggi.ex.util.Move;
import com.game.janggi.ex.util.Point;
import com.game.janggi.ex.util.Points;

public class Jol implements Moveable {

  private Points points = new Points(5);

  public Jol() {}

  public Iterator<MoveChose> moveable(Point nowpoint, Piece piece, Board board) {
 
    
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
            case UP:
              moveChack(Move.RIGHTDOWN.go(nowpoint), piece, board);
              moveChack(Move.LEFTDOWN.go(nowpoint), piece, board);
              break;
            case RIGHTDOWN:
              moveChack(Move.RIGHTDOWN.go(nowpoint), piece, board);
              break;
            case LEFTDOWN:
              moveChack(Move.LEFTDOWN.go(nowpoint), piece, board);
          }
          break;
        case Cho:
          switch (move) {
            case UP:
              moveChack(Move.RIGHTUP.go(nowpoint), piece, board);
              moveChack(Move.LEFTUP.go(nowpoint), piece, board);
              break;
            case RIGHTUP:
              moveChack(Move.RIGHTUP.go(nowpoint), piece, board);
              break;
            case LEFTUP:
              moveChack(Move.LEFTUP.go(nowpoint), piece, board);
          }
      }      
    return null;
  }

  public boolean move(Point p) {

    return false;
  }

  private boolean moveChack(Point point, Piece piece, Board Point p) {
    tmp_piece = board.getPiece(p);
    if (tmp_piece == null) {
      points.add(p);
      return true;
    }
    if (jol.isTeam(tmp_piece)) {
      points.add(p);
    }
    return false;
  }
}
