package com.game.janggi;

public enum Type {
  King(1, 0), //
  Cha(2, 14), //
  Po(3, 8), //
  Ma(4, 4), //
  Sang(5, 3), //
  Sa(6, 3), //
  Jol(7, 1);

  public final int code;
  public final int score;

  private Type(int code, int score) {
    this.code = code;
    this.score = score;
  }
}
