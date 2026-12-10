package com.game.janggi.ex.ex1;

import java.util.Iterator;
import com.game.janggi.Piece;
import com.game.janggi.ex.mod.Board;
import com.game.janggi.ex.util.Point;

// ★Playername1
// (3) 05:00
// ⬛⬛⬛⬛⬛⬛⬛⬛⬛
// ⬛⬛⬛⬛⬛⬛⬛⬛⬛
// ⬛⬛⬛⬛⬛⬛⬛⬛⬛
// ⬛⬛⬛⬛⬛⬛⬛⬛⬛
// ⬛⬛⬛⬛⬛⬛⬛⬛⬛
// ⬛⬛⬛⬛⬛⬛⬛⬛⬛
// ⬛⬛⬛⬛⬛⬛⬛⬛⬛
// (3) 05:00
// ☆Playname2

public class Displays {

  private StringBuffer dot = new StringBuffer();
  private StringBuffer screenboard = new StringBuffer();

  private String[] mark_turn = {"★", "☆"};
  private String[] mark_background = {"⬛", "□"};
  private String[] mark_movable = {"▣", "⭕"};

  private String[] player = {"player1", "player2"};
  public boolean turn = true;

  public Displays() {

    player(turn, player[0]);
    time(3, 5, 0);

    for (int y = 0; y < 10; y++) {
      for (int x = 0; x < 9; x++) {
        screenboard.append(mark_background[1]);
      }
      screenboard.append("\n");
    }
    dot.append(screenboard);

    time(3, 5, 0);
    player(!turn, player[1]);
  }

  private void player(boolean turn, String player) {
    dot.append(mark_turn[turn ? 0 : 1]);
    dot.append(" ");
    dot.append(player);
    dot.append("\n");
  }

  private void time(int count, int minte, int sec) {
    dot.append("         ( ");
    dot.append(count);
    dot.append(" ) ");
    dot.append(String.format("%02d : %02d", minte, sec));
    dot.append("\n");
  }

  private void reSetMovable() {

  }

  public void moveable(Iterator<Point> moves) {
    reSetMovable();
    if (moves != null) {
      while (moves.hasNext()) {
        Point mp = moves.next();
        System.out.println("x" + mp.x + " y" + mp.y);
      }
    }
    screen();
  }

  public void displaysUpdata(Board board) {

    Iterator<Point> iter = board.getPiecePointList();
    while (iter.hasNext()) {
      Point point = iter.next();
      Piece piece = board.getPiece(point);
      System.out.println("정보" + point + piece);
      int re = point.x + point.y;
      screenboard.replace(re, re + 1, getPieceMark(piece));

    }
    screen();
  }

  private void screen() {
    // dot.delete(0, dot.capacity());
    System.out.println(dot);
  }

  private String getPieceMark(Piece piece) {
    if (piece != null) {
      switch (piece.group) {
        case Han:
          switch (piece.type) {
            case King:
              return "🦁";
            case Cha:
              return "🐅";
            case Po:
              return "🦌";
            case Ma:
              return "🐴";
            case Sang:
              return "🐘";
            case Sa:
              return "🐀";
            case Jol:
              return "🐵";
          }
        case Cho:
          switch (piece.type) {
            case King:
              return "🤴";
            case Cha:
              return "👮‍♂️";
            case Po:
              return "👨‍🚒";
            case Ma:
              return "👨‍🍳";
            case Sang:
              return "👨‍🔧";
            case Sa:
              return "👨‍🏫";
            case Jol:
              return "👨‍🌾";
          }
      }
    }
    return mark_background[0];
  }

  public static void main(String[] args) {
    Displays ds = new Displays();
    DefaultBoard exboard = new DefaultBoard();

    ds.displaysUpdata(exboard);
    ds.screen();
  }
}
