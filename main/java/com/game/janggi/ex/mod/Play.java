package com.game.janggi.ex.mod;

public interface Play {

  public boolean turnEnd(Piece number);

  public Piece gameover();

  public boolean turn();

  public Piece getTime();

  public boolean team();

}
