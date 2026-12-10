package com.game.janggi.ex.util;

import com.game.janggi.Group;
import com.game.janggi.ex.Board;
import com.game.janggi.Piece;

public class InBoard {

  private Board board;
  private Group group;
  private boolean turn = false;

  public InBoard(Board board, Group group) {
    this.board = board;
    this.group = group;
  }

  public boolean isTurn() {
    return turn;
  }

  public Piece getPiece(Point point) {
    return board.getPiece(point);
  }

  public boolean setMove() {

    return true;
  }

}
